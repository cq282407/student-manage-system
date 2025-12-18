package com.example.studentgrade.service;

import com.example.studentgrade.dao.ClazzMapper;
import com.example.studentgrade.entity.Clazz;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 班级服务类
 */
@Service
public class ClazzService {

    @Autowired
    private ClazzMapper clazzMapper;

    public Clazz findById(Integer id) {
        return clazzMapper.findById(id);
    }

    public List<Clazz> findAll() {
        return clazzMapper.findAll();
    }

    public List<Clazz> findByMajorId(Integer majorId) {
        return clazzMapper.findByMajorId(majorId);
    }

    public int save(Clazz clazz) {
        return clazzMapper.insert(clazz);
    }

    public int update(Clazz clazz) {
        return clazzMapper.update(clazz);
    }

    public int deleteById(Integer id) {
        return clazzMapper.deleteById(id);
    }
}
