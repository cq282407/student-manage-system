package com.example.studentgrade.dao;

import com.example.studentgrade.entity.StudentCourse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 选课记录Mapper接口
 */
@Mapper
public interface StudentCourseMapper {

    // 根据学生ID查询选课列表
    List<StudentCourse> findByStudentId(Integer studentId);

    // 根据课程ID查询选课学生
    List<StudentCourse> findByCourseId(Integer courseId);

    // 查询是否已选课
    StudentCourse findByStudentAndCourse(@Param("studentId") Integer studentId, @Param("courseId") Integer courseId);

    // 新增选课
    int insert(StudentCourse studentCourse);

    // 退选(更新状态)
    int updateStatus(@Param("studentId") Integer studentId, @Param("courseId") Integer courseId,
            @Param("status") Integer status);

    // 删除选课记录
    int delete(@Param("studentId") Integer studentId, @Param("courseId") Integer courseId);

    // 统计课程选课人数
    int countByCourseId(Integer courseId);
}
