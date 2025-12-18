package com.example.studentgrade.dao;

import com.example.studentgrade.entity.Department;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

/**
 * 院系Mapper接口
 */
@Mapper
public interface DepartmentMapper {

    Department findById(Integer id);

    List<Department> findAll();

    int insert(Department department);

    int update(Department department);

    int deleteById(Integer id);
}
