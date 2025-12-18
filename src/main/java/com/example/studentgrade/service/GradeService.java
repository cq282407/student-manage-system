package com.example.studentgrade.service;

import com.example.studentgrade.dao.GradeMapper;
import com.example.studentgrade.entity.Grade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

/**
 * 成绩服务类
 */
@Service
public class GradeService {

    @Autowired
    private GradeMapper gradeMapper;

    public Grade findById(Integer id) {
        return gradeMapper.findById(id);
    }

    public List<Grade> findByStudentId(Integer studentId) {
        return gradeMapper.findByStudentId(studentId);
    }

    public List<Grade> findByCourseId(Integer courseId) {
        return gradeMapper.findByCourseId(courseId);
    }

    public Grade findByStudentAndCourse(Integer studentId, Integer courseId) {
        return gradeMapper.findByStudentAndCourse(studentId, courseId);
    }

    public int save(Grade grade) {
        // 计算绩点和等级
        calculateGradePointAndLevel(grade);
        return gradeMapper.insert(grade);
    }

    public int update(Grade grade) {
        // 计算绩点和等级
        calculateGradePointAndLevel(grade);
        return gradeMapper.update(grade);
    }

    public int deleteById(Integer id) {
        return gradeMapper.deleteById(id);
    }

    public Double avgScoreByStudentId(Integer studentId) {
        return gradeMapper.avgScoreByStudentId(studentId);
    }

    public Double avgScoreByCourseId(Integer courseId) {
        return gradeMapper.avgScoreByCourseId(courseId);
    }

    /**
     * 根据分数计算绩点和等级
     */
    private void calculateGradePointAndLevel(Grade grade) {
        if (grade.getScore() == null)
            return;

        double score = grade.getScore().doubleValue();
        BigDecimal gradePoint;
        String gradeLevel;

        if (score >= 90) {
            gradePoint = new BigDecimal("4.0");
            gradeLevel = "优秀";
        } else if (score >= 80) {
            gradePoint = new BigDecimal("3.5");
            gradeLevel = "良好";
        } else if (score >= 70) {
            gradePoint = new BigDecimal("2.8");
            gradeLevel = "中等";
        } else if (score >= 60) {
            gradePoint = new BigDecimal("2.0");
            gradeLevel = "及格";
        } else {
            gradePoint = new BigDecimal("0.0");
            gradeLevel = "不及格";
        }

        grade.setGradePoint(gradePoint);
        grade.setGradeLevel(gradeLevel);
    }
}
