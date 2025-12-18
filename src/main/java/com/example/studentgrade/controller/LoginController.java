package com.example.studentgrade.controller;

import com.example.studentgrade.entity.User;
import com.example.studentgrade.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;

/**
 * 登录控制器
 */
@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    /**
     * 首页跳转到登录页
     */
    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    /**
     * 登录页面
     */
    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        // 清除旧的登录信息，防止账号切换时出现问题
        session.invalidate();
        return "login";
    }

    /**
     * 登录处理
     */
    @PostMapping("/login")
    public String login(@RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model) {
        User user = userService.login(username, password);
        if (user == null) {
            model.addAttribute("error", "用户名或密码错误，或账号已被禁用");
            return "login";
        }

        // 保存用户到session
        session.setAttribute("loginUser", user);

        // 根据角色跳转到不同首页
        switch (user.getRole()) {
            case "ADMIN":
                return "redirect:/admin/index";
            case "EDUCATOR":
                return "redirect:/educator/index";
            case "TEACHER":
                return "redirect:/teacher/index";
            case "STUDENT":
                return "redirect:/student/index";
            default:
                return "redirect:/login";
        }
    }

    /**
     * 退出登录
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    /**
     * 修改密码页面
     */
    @GetMapping("/password")
    public String passwordPage() {
        return "password";
    }

    /**
     * 修改密码处理
     */
    @PostMapping("/password")
    @ResponseBody
    public String updatePassword(@RequestParam String oldPassword,
            @RequestParam String newPassword,
            HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            return "请先登录";
        }
        int result = userService.updatePassword(user.getId(), oldPassword, newPassword);
        if (result > 0) {
            return "success";
        }
        return "原密码错误";
    }
}
