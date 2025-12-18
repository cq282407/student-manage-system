package com.example.studentgrade.dao;

import com.example.studentgrade.entity.Major;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

/**
 * 专业Mapper接口
 */
@Mapper
public interface MajorMapper {

    Major findById(Integer id);

    List<Major> findAll();

    List<Major> findByDeptId(Integer deptId);

    int insert(Major major);

    int update(Major major);

    int deleteById(Integer id);
}
