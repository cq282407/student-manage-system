package com.example.studentgrade.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 成绩实体类
 */
@Data
public class Grade {
    private Integer id;
    private Integer studentId;
    private Integer courseId;
    private BigDecimal score;
    private BigDecimal gradePoint;
    private String gradeLevel;
    private String examType;
    private String remark;
    private Date recordTime;
    private Date updateTime;

    // 关联对象
    private User student;
    private Course course;
}
