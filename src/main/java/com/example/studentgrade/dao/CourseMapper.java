package com.example.studentgrade.dao;

import com.example.studentgrade.entity.Course;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 课程Mapper接口
 */
@Mapper
public interface CourseMapper {

    // 根据ID查询
    Course findById(Integer id);

    // 查询所有课程
    List<Course> findAll();

    // 根据教师ID查询课程
    List<Course> findByTeacherId(Integer teacherId);

    // 根据院系ID查询课程
    List<Course> findByDeptId(Integer deptId);

    // 查询可选课程(status=1)
    List<Course> findAvailable();

    // 新增课程
    int insert(Course course);

    // 更新课程
    int update(Course course);

    // 删除课程
    int deleteById(Integer id);

    // 更新选课人数
    int updateCurrentStudents(@Param("id") Integer id, @Param("count") Integer count);

    // 统计课程数量
    int count();
}
