package com.example.studentgrade.entity;

import lombok.Data;
import java.util.Date;

/**
 * 班级实体类
 */
@Data
public class Clazz {
    private Integer id;
    private String className;
    private String classCode;
    private Integer majorId;
    private Integer gradeYear;
    private Date createTime;
    private Date updateTime;
    
    // 关联对象
    private Major major;
}
