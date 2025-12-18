package com.example.studentgrade.entity;

import lombok.Data;
import java.util.Date;

/**
 * 用户实体类 (管理员/教务员/教师/学生)
 */
@Data
public class User {
    private Integer id;
    private String username;
    private String password;
    private String realName;
    private String role;        // ADMIN, EDUCATOR, TEACHER, STUDENT
    private String gender;
    private String phone;
    private String email;
    private Integer deptId;
    private Integer classId;
    private Integer status;
    private Date createTime;
    private Date updateTime;
    
    // 关联对象
    private Department department;
    private Clazz clazz;
}
