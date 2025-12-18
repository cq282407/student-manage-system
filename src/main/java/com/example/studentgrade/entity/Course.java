package com.example.studentgrade.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 课程实体类
 */
@Data
public class Course {
    private Integer id;
    private String courseName;
    private String courseCode;
    private BigDecimal credit;
    private Integer hours;
    private Integer teacherId;
    private Integer deptId;
    private String semester;
    private Integer maxStudents;
    private Integer currentStudents;
    private String description;
    private Integer status;
    private Date createTime;
    private Date updateTime;
    
    // 关联对象
    private User teacher;
    private Department department;
}
