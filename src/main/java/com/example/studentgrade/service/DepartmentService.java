package com.example.studentgrade.service;

import com.example.studentgrade.dao.DepartmentMapper;
import com.example.studentgrade.entity.Department;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 院系服务类
 */
@Service
public class DepartmentService {

    @Autowired
    private DepartmentMapper departmentMapper;

    public Department findById(Integer id) {
        return departmentMapper.findById(id);
    }

    public List<Department> findAll() {
        return departmentMapper.findAll();
    }

    public int save(Department department) {
        return departmentMapper.insert(department);
    }

    public int update(Department department) {
        return departmentMapper.update(department);
    }

    public int deleteById(Integer id) {
        return departmentMapper.deleteById(id);
    }
}
