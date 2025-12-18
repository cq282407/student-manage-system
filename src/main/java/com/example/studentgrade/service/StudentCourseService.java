package com.example.studentgrade.service;

import com.example.studentgrade.dao.CourseMapper;
import com.example.studentgrade.dao.StudentCourseMapper;
import com.example.studentgrade.entity.Course;
import com.example.studentgrade.entity.StudentCourse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * 选课服务类
 */
@Service
public class StudentCourseService {

    @Autowired
    private StudentCourseMapper studentCourseMapper;

    @Autowired
    private CourseMapper courseMapper;

    public List<StudentCourse> findByStudentId(Integer studentId) {
        return studentCourseMapper.findByStudentId(studentId);
    }

    public List<StudentCourse> findByCourseId(Integer courseId) {
        return studentCourseMapper.findByCourseId(courseId);
    }

    /**
     * 学生选课
     */
    @Transactional
    public String selectCourse(Integer studentId, Integer courseId) {
        // 检查是否已选
        StudentCourse existing = studentCourseMapper.findByStudentAndCourse(studentId, courseId);
        if (existing != null && existing.getStatus() == 1) {
            return "您已选择该课程";
        }

        // 检查课程容量
        Course course = courseMapper.findById(courseId);
        if (course == null) {
            return "课程不存在";
        }
        if (course.getStatus() != 1) {
            return "该课程未开放选课";
        }
        if (course.getCurrentStudents() >= course.getMaxStudents()) {
            return "课程已满";
        }

        // 选课
        if (existing != null) {
            // 重新选课
            studentCourseMapper.updateStatus(studentId, courseId, 1);
        } else {
            StudentCourse sc = new StudentCourse();
            sc.setStudentId(studentId);
            sc.setCourseId(courseId);
            studentCourseMapper.insert(sc);
        }

        // 更新选课人数
        int count = studentCourseMapper.countByCourseId(courseId);
        courseMapper.updateCurrentStudents(courseId, count);

        return "选课成功";
    }

    /**
     * 学生退选
     */
    @Transactional
    public String dropCourse(Integer studentId, Integer courseId) {
        StudentCourse existing = studentCourseMapper.findByStudentAndCourse(studentId, courseId);
        if (existing == null || existing.getStatus() != 1) {
            return "未选择该课程";
        }

        studentCourseMapper.updateStatus(studentId, courseId, 0);

        // 更新选课人数
        int count = studentCourseMapper.countByCourseId(courseId);
        courseMapper.updateCurrentStudents(courseId, count);

        return "退选成功";
    }
}
