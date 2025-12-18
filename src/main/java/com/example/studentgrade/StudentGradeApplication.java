package com.example.studentgrade;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 学生成绩管理系统 - 主启动类
 * 数据库原理课程期末大作业
 */
@SpringBootApplication
public class StudentGradeApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentGradeApplication.class, args);
        System.out.println("=================================");
        System.out.println("  学生成绩管理系统启动成功！");
        System.out.println("  访问地址: http://localhost:8080");
        System.out.println("=================================");
    }
}
