package com.example.studentgrade.entity;

import lombok.Data;
import java.util.Date;

/**
 * 院系实体类
 */
@Data
public class Department {
    private Integer id;
    private String deptName;
    private String deptCode;
    private String description;
    private Date createTime;
    private Date updateTime;
}
