package com.example.studentgrade.controller;

import com.example.studentgrade.entity.*;
import com.example.studentgrade.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.util.List;

/**
 * 教师控制器
 */
@Controller
@RequestMapping("/teacher")
public class TeacherController {

    @Autowired
    private CourseService courseService;
    @Autowired
    private GradeService gradeService;
    @Autowired
    private StudentCourseService studentCourseService;

    /**
     * 教师首页
     */
    @GetMapping("/index")
    public String index(HttpSession session, Model model) {
        User teacher = (User) session.getAttribute("loginUser");
        List<Course> courses = courseService.findByTeacherId(teacher.getId());
        model.addAttribute("courseCount", courses.size());
        return "teacher/index";
    }

    /**
     * 我的课程
     */
    @GetMapping("/courses")
    public String myCourses(HttpSession session, Model model) {
        User teacher = (User) session.getAttribute("loginUser");
        model.addAttribute("courses", courseService.findByTeacherId(teacher.getId()));
        return "teacher/course-list";
    }

    /**
     * 课程学生列表 (成绩录入)
     */
    @GetMapping("/course/{courseId}/students")
    public String courseStudents(@PathVariable Integer courseId, Model model) {
        Course course = courseService.findById(courseId);
        List<StudentCourse> studentCourses = studentCourseService.findByCourseId(courseId);
        List<Grade> grades = gradeService.findByCourseId(courseId);

        model.addAttribute("course", course);
        model.addAttribute("studentCourses", studentCourses);
        model.addAttribute("grades", grades);
        return "teacher/grade-entry";
    }

    /**
     * 录入/修改成绩
     */
    @PostMapping("/grade/save")
    @ResponseBody
    public String saveGrade(@RequestParam Integer studentId,
            @RequestParam Integer courseId,
            @RequestParam BigDecimal score) {
        Grade existing = gradeService.findByStudentAndCourse(studentId, courseId);
        if (existing != null) {
            existing.setScore(score);
            gradeService.update(existing);
        } else {
            Grade grade = new Grade();
            grade.setStudentId(studentId);
            grade.setCourseId(courseId);
            grade.setScore(score);
            gradeService.save(grade);
        }
        return "success";
    }

    /**
     * 成绩统计
     */
    @GetMapping("/course/{courseId}/statistics")
    public String courseStatistics(@PathVariable Integer courseId, Model model) {
        Course course = courseService.findById(courseId);
        List<Grade> grades = gradeService.findByCourseId(courseId);
        Double avgScore = gradeService.avgScoreByCourseId(courseId);

        // 统计各分数段人数
        int excellentCount = 0, goodCount = 0, mediumCount = 0, passCount = 0, failCount = 0;
        for (Grade g : grades) {
            if (g.getScore() == null)
                continue;
            double s = g.getScore().doubleValue();
            if (s >= 90)
                excellentCount++;
            else if (s >= 80)
                goodCount++;
            else if (s >= 70)
                mediumCount++;
            else if (s >= 60)
                passCount++;
            else
                failCount++;
        }

        model.addAttribute("course", course);
        model.addAttribute("grades", grades);
        model.addAttribute("avgScore", avgScore);
        model.addAttribute("excellentCount", excellentCount);
        model.addAttribute("goodCount", goodCount);
        model.addAttribute("mediumCount", mediumCount);
        model.addAttribute("passCount", passCount);
        model.addAttribute("failCount", failCount);

        return "teacher/grade-statistics";
    }
}
