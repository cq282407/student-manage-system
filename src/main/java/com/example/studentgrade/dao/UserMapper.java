package com.example.studentgrade.dao;

import com.example.studentgrade.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 用户Mapper接口
 */
@Mapper
public interface UserMapper {

    // 根据用户名查询
    User findByUsername(String username);

    // 根据ID查询
    User findById(Integer id);

    // 查询所有用户
    List<User> findAll();

    // 根据角色查询用户列表
    List<User> findByRole(String role);

    // 根据院系查询用户
    List<User> findByDeptId(Integer deptId);

    // 根据班级查询学生
    List<User> findByClassId(Integer classId);

    // 新增用户
    int insert(User user);

    // 更新用户
    int update(User user);

    // 删除用户
    int deleteById(Integer id);

    // 更新密码
    int updatePassword(@Param("id") Integer id, @Param("password") String password);

    // 统计用户数量
    int countByRole(String role);
}
