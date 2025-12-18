package com.example.studentgrade.entity;

import lombok.Data;
import java.util.Date;

/**
 * 专业实体类
 */
@Data
public class Major {
    private Integer id;
    private String majorName;
    private String majorCode;
    private Integer deptId;
    private String description;
    private Date createTime;
    private Date updateTime;
    
    // 关联对象
    private Department department;
}
