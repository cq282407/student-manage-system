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
 * 学生控制器
 */
@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private CourseService courseService;
    @Autowired
    private GradeService gradeService;
    @Autowired
    private StudentCourseService studentCourseService;

    /**
     * 学生首页
     */
    @GetMapping("/index")
    public String index(HttpSession session, Model model) {
        User student = (User) session.getAttribute("loginUser");
        List<StudentCourse> myCourses = studentCourseService.findByStudentId(student.getId());
        List<Grade> myGrades = gradeService.findByStudentId(student.getId());
        Double avgScore = gradeService.avgScoreByStudentId(student.getId());

        model.addAttribute("courseCount", myCourses.size());
        model.addAttribute("gradeCount", myGrades.size());
        model.addAttribute("avgScore", avgScore != null ? String.format("%.2f", avgScore) : "暂无");
        return "student/index";
    }

    /**
     * 可选课程列表
     */
    @GetMapping("/courses/available")
    public String availableCourses(HttpSession session, Model model) {
        User student = (User) session.getAttribute("loginUser");
        List<Course> courses = courseService.findAvailable();
        List<StudentCourse> myCourses = studentCourseService.findByStudentId(student.getId());

        model.addAttribute("courses", courses);
        model.addAttribute("myCourses", myCourses);
        return "student/course-select";
    }

    /**
     * 选课
     */
    @PostMapping("/course/select")
    @ResponseBody
    public String selectCourse(@RequestParam Integer courseId, HttpSession session) {
        User student = (User) session.getAttribute("loginUser");
        return studentCourseService.selectCourse(student.getId(), courseId);
    }

    /**
     * 退选
     */
    @PostMapping("/course/drop")
    @ResponseBody
    public String dropCourse(@RequestParam Integer courseId, HttpSession session) {
        User student = (User) session.getAttribute("loginUser");
        return studentCourseService.dropCourse(student.getId(), courseId);
    }

    /**
     * 我的课程
     */
    @GetMapping("/courses")
    public String myCourses(HttpSession session, Model model) {
        User student = (User) session.getAttribute("loginUser");
        model.addAttribute("studentCourses", studentCourseService.findByStudentId(student.getId()));
        return "student/my-courses";
    }

    /**
     * 我的成绩
     */
    @GetMapping("/grades")
    public String myGrades(HttpSession session, Model model) {
        User student = (User) session.getAttribute("loginUser");
        List<Grade> grades = gradeService.findByStudentId(student.getId());
        Double avgScore = gradeService.avgScoreByStudentId(student.getId());

        model.addAttribute("grades", grades);
        model.addAttribute("avgScore", avgScore);
        return "student/my-grades";
    }
}
