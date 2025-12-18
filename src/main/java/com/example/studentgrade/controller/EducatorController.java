package com.example.studentgrade.controller;

import com.example.studentgrade.entity.*;
import com.example.studentgrade.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 教务员控制器
 */
@Controller
@RequestMapping("/educator")
public class EducatorController {

    @Autowired
    private CourseService courseService;
    @Autowired
    private UserService userService;
    @Autowired
    private DepartmentService departmentService;

    /**
     * 教务员首页
     */
    @GetMapping("/index")
    public String index(Model model) {
        model.addAttribute("courseCount", courseService.count());
        model.addAttribute("studentCount", userService.countByRole("STUDENT"));
        return "educator/index";
    }

    /**
     * 课程列表
     */
    @GetMapping("/courses")
    public String courseList(Model model) {
        model.addAttribute("courses", courseService.findAll());
        return "educator/course-list";
    }

    /**
     * 添加课程页面
     */
    @GetMapping("/course/add")
    public String courseAddPage(Model model) {
        model.addAttribute("teachers", userService.findTeachers());
        model.addAttribute("departments", departmentService.findAll());
        return "educator/course-form";
    }

    /**
     * 编辑课程页面
     */
    @GetMapping("/course/edit/{id}")
    public String courseEditPage(@PathVariable Integer id, Model model) {
        model.addAttribute("course", courseService.findById(id));
        model.addAttribute("teachers", userService.findTeachers());
        model.addAttribute("departments", departmentService.findAll());
        return "educator/course-form";
    }

    /**
     * 保存课程
     */
    @PostMapping("/course/save")
    public String courseSave(Course course) {
        if (course.getId() == null) {
            courseService.save(course);
        } else {
            courseService.update(course);
        }
        return "redirect:/educator/courses";
    }

    /**
     * 删除课程
     */
    @GetMapping("/course/delete/{id}")
    public String courseDelete(@PathVariable Integer id) {
        courseService.deleteById(id);
        return "redirect:/educator/courses";
    }

    /**
     * 开放/关闭选课
     */
    @GetMapping("/course/toggle/{id}")
    public String courseToggle(@PathVariable Integer id) {
        Course course = courseService.findById(id);
        if (course != null) {
            course.setStatus(course.getStatus() == 1 ? 0 : 1);
            courseService.update(course);
        }
        return "redirect:/educator/courses";
    }
}
