package com.example.studentgrade.service;

import com.example.studentgrade.dao.MajorMapper;
import com.example.studentgrade.entity.Major;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 专业服务类
 */
@Service
public class MajorService {

    @Autowired
    private MajorMapper majorMapper;

    public Major findById(Integer id) {
        return majorMapper.findById(id);
    }

    public List<Major> findAll() {
        return majorMapper.findAll();
    }

    public List<Major> findByDeptId(Integer deptId) {
        return majorMapper.findByDeptId(deptId);
    }

    public int save(Major major) {
        return majorMapper.insert(major);
    }

    public int update(Major major) {
        return majorMapper.update(major);
    }

    public int deleteById(Integer id) {
        return majorMapper.deleteById(id);
    }
}
