package com.example.studentgrade.config;

import com.example.studentgrade.entity.User;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * 登录拦截器
 */
@Component
public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loginUser");

        if (user == null) {
            response.sendRedirect("/login");
            return false;
        }

        // 检查权限
        String uri = request.getRequestURI();
        String role = user.getRole();

        if (uri.startsWith("/admin") && !"ADMIN".equals(role)) {
            response.sendRedirect("/" + role.toLowerCase() + "/index");
            return false;
        }
        if (uri.startsWith("/educator") && !"EDUCATOR".equals(role) && !"ADMIN".equals(role)) {
            response.sendRedirect("/" + role.toLowerCase() + "/index");
            return false;
        }
        if (uri.startsWith("/teacher") && !"TEACHER".equals(role) && !"ADMIN".equals(role)) {
            response.sendRedirect("/" + role.toLowerCase() + "/index");
            return false;
        }
        if (uri.startsWith("/student") && !"STUDENT".equals(role)) {
            response.sendRedirect("/" + role.toLowerCase() + "/index");
            return false;
        }

        return true;
    }
}
