package com.example.studentgrade.entity;

import lombok.Data;
import java.util.Date;

/**
 * 选课记录实体类
 */
@Data
public class StudentCourse {
    private Integer id;
    private Integer studentId;
    private Integer courseId;
    private Date selectTime;
    private Integer status;

    // 关联对象
    private User student;
    private Course course;
}
