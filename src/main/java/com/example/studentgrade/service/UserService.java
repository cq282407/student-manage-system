package com.example.studentgrade.service;

import com.example.studentgrade.dao.UserMapper;
import com.example.studentgrade.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 用户服务类
 */
@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    /**
     * 用户登录验证
     */
    public User login(String username, String password) {
        User user = userMapper.findByUsername(username);
        if (user != null && user.getPassword().equals(password) && user.getStatus() == 1) {
            return user;
        }
        return null;
    }

    public User findById(Integer id) {
        return userMapper.findById(id);
    }

    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    public List<User> findAll() {
        return userMapper.findAll();
    }

    public List<User> findByRole(String role) {
        return userMapper.findByRole(role);
    }

    public List<User> findStudents() {
        return userMapper.findByRole("STUDENT");
    }

    public List<User> findTeachers() {
        return userMapper.findByRole("TEACHER");
    }

    public int save(User user) {
        if (user.getStatus() == null) {
            user.setStatus(1);
        }
        return userMapper.insert(user);
    }

    public int update(User user) {
        return userMapper.update(user);
    }

    public int deleteById(Integer id) {
        return userMapper.deleteById(id);
    }

    public int updatePassword(Integer id, String oldPassword, String newPassword) {
        User user = userMapper.findById(id);
        if (user != null && user.getPassword().equals(oldPassword)) {
            return userMapper.updatePassword(id, newPassword);
        }
        return 0;
    }

    public int countByRole(String role) {
        return userMapper.countByRole(role);
    }
}
