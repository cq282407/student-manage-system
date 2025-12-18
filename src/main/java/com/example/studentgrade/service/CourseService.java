package com.example.studentgrade.service;

import com.example.studentgrade.dao.CourseMapper;
import com.example.studentgrade.dao.StudentCourseMapper;
import com.example.studentgrade.entity.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 课程服务类
 */
@Service
public class CourseService {

    @Autowired
    private CourseMapper courseMapper;

    @Autowired
    private StudentCourseMapper studentCourseMapper;

    public Course findById(Integer id) {
        return courseMapper.findById(id);
    }

    public List<Course> findAll() {
        return courseMapper.findAll();
    }

    public List<Course> findByTeacherId(Integer teacherId) {
        return courseMapper.findByTeacherId(teacherId);
    }

    public List<Course> findAvailable() {
        return courseMapper.findAvailable();
    }

    public int save(Course course) {
        if (course.getStatus() == null) {
            course.setStatus(1);
        }
        if (course.getCurrentStudents() == null) {
            course.setCurrentStudents(0);
        }
        return courseMapper.insert(course);
    }

    public int update(Course course) {
        return courseMapper.update(course);
    }

    public int deleteById(Integer id) {
        return courseMapper.deleteById(id);
    }

    public void updateCurrentStudents(Integer courseId) {
        int count = studentCourseMapper.countByCourseId(courseId);
        courseMapper.updateCurrentStudents(courseId, count);
    }

    public int count() {
        return courseMapper.count();
    }
}
