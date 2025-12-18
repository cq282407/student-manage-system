package com.example.studentgrade.dao;

import com.example.studentgrade.entity.Grade;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 成绩Mapper接口
 */
@Mapper
public interface GradeMapper {

    // 根据ID查询
    Grade findById(Integer id);

    // 根据学生ID查询成绩列表
    List<Grade> findByStudentId(Integer studentId);

    // 根据课程ID查询成绩列表
    List<Grade> findByCourseId(Integer courseId);

    // 根据学生ID和课程ID查询
    Grade findByStudentAndCourse(@Param("studentId") Integer studentId, @Param("courseId") Integer courseId);

    // 新增成绩
    int insert(Grade grade);

    // 更新成绩
    int update(Grade grade);

    // 删除成绩
    int deleteById(Integer id);

    // 统计学生平均分
    Double avgScoreByStudentId(Integer studentId);

    // 统计课程平均分
    Double avgScoreByCourseId(Integer courseId);
}
