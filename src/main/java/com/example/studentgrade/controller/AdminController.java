package com.example.studentgrade.controller;

import com.example.studentgrade.entity.*;
import com.example.studentgrade.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 管理员控制器
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;
    @Autowired
    private CourseService courseService;
    @Autowired
    private DepartmentService departmentService;
    @Autowired
    private MajorService majorService;
    @Autowired
    private ClazzService clazzService;

    /**
     * 管理员首页
     */
    @GetMapping("/index")
    public String index(Model model) {
        model.addAttribute("studentCount", userService.countByRole("STUDENT"));
        model.addAttribute("teacherCount", userService.countByRole("TEACHER"));
        model.addAttribute("courseCount", courseService.count());
        return "admin/index";
    }

    // ========== 用户管理 ==========

    @GetMapping("/users")
    public String userList(Model model) {
        model.addAttribute("users", userService.findAll());
        return "admin/user-list";
    }

    @GetMapping("/user/add")
    public String userAddPage(Model model) {
        model.addAttribute("departments", departmentService.findAll());
        model.addAttribute("classes", clazzService.findAll());
        return "admin/user-form";
    }

    @GetMapping("/user/edit/{id}")
    public String userEditPage(@PathVariable Integer id, Model model) {
        model.addAttribute("user", userService.findById(id));
        model.addAttribute("departments", departmentService.findAll());
        model.addAttribute("classes", clazzService.findAll());
        return "admin/user-form";
    }

    @PostMapping("/user/save")
    public String userSave(User user) {
        if (user.getId() == null) {
            // 默认密码123456
            if (user.getPassword() == null || user.getPassword().isEmpty()) {
                user.setPassword("123456");
            }
            userService.save(user);
        } else {
            userService.update(user);
        }
        return "redirect:/admin/users";
    }

    @GetMapping("/user/delete/{id}")
    @ResponseBody
    public String userDelete(@PathVariable Integer id) {
        try {
            userService.deleteById(id);
            return "success";
        } catch (Exception e) {
            return "fail: 无法删除，该用户可能涉及其他数据（如成绩、课程等）";
        }
    }

    // ========== 院系管理 ==========

    @GetMapping("/departments")
    public String deptList(Model model) {
        model.addAttribute("departments", departmentService.findAll());
        return "admin/dept-list";
    }

    @PostMapping("/dept/save")
    @ResponseBody
    public String deptSave(Department department) {
        if (department.getId() == null) {
            departmentService.save(department);
        } else {
            departmentService.update(department);
        }
        return "success";
    }

    @GetMapping("/dept/delete/{id}")
    @ResponseBody
    public String deptDelete(@PathVariable Integer id) {
        try {
            departmentService.deleteById(id);
            return "success";
        } catch (Exception e) {
            return "fail: 无法删除，该院系下可能存在专业";
        }
    }

    // ========== 专业管理 ==========

    @GetMapping("/majors")
    public String majorList(Model model) {
        model.addAttribute("majors", majorService.findAll());
        model.addAttribute("departments", departmentService.findAll());
        return "admin/major-list";
    }

    @PostMapping("/major/save")
    @ResponseBody
    public String majorSave(Major major) {
        if (major.getId() == null) {
            majorService.save(major);
        } else {
            majorService.update(major);
        }
        return "success";
    }

    @GetMapping("/major/delete/{id}")
    @ResponseBody
    public String majorDelete(@PathVariable Integer id) {
        try {
            majorService.deleteById(id);
            return "success";
        } catch (Exception e) {
            return "fail: 无法删除，该专业下可能存在班级";
        }
    }

    // ========== 班级管理 ==========

    @GetMapping("/classes")
    public String classList(Model model) {
        model.addAttribute("classes", clazzService.findAll());
        model.addAttribute("majors", majorService.findAll());
        return "admin/class-list";
    }

    @PostMapping("/class/save")
    @ResponseBody
    public String classSave(Clazz clazz) {
        if (clazz.getId() == null) {
            clazzService.save(clazz);
        } else {
            clazzService.update(clazz);
        }
        return "success";
    }

    @GetMapping("/class/delete/{id}")
    @ResponseBody
    public String classDelete(@PathVariable Integer id) {
        try {
            clazzService.deleteById(id);
            return "success";
        } catch (Exception e) {
            return "fail: 无法删除，该班级下可能存在学生";
        }
    }
}
