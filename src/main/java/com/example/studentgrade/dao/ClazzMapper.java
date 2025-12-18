package com.example.studentgrade.dao;

import com.example.studentgrade.entity.Clazz;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

/**
 * 班级Mapper接口
 */
@Mapper
public interface ClazzMapper {

    Clazz findById(Integer id);

    List<Clazz> findAll();

    List<Clazz> findByMajorId(Integer majorId);

    int insert(Clazz clazz);

    int update(Clazz clazz);

    int deleteById(Integer id);
}
