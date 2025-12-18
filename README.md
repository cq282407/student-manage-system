# 学生成绩管理系统

西工大数据库原理课程期末大作业 - 基于 Spring Boot 的学生成绩管理系统

## 技术栈

- **后端**: Spring Boot 2.7.16 + MyBatis
- **前端**: Thymeleaf + Bootstrap
- **数据库**: MySQL 8.0+
- **JDK**: 1.8+

## 功能模块

### 角色权限

| 角色 | 功能 |
|------|------|
| 管理员 (ADMIN) | 用户管理、院系管理、专业管理、班级管理 |
| 教务员 (EDUCATOR) | 课程管理、开课管理 |
| 教师 (TEACHER) | 成绩录入、成绩统计、查看授课课程 |
| 学生 (STUDENT) | 选课、退课、查看成绩、查看已选课程 |

### 数据库表结构

- `department` - 院系表
- `major` - 专业表
- `clazz` - 班级表
- `sys_user` - 用户表
- `course` - 课程表
- `student_course` - 选课表
- `grade` - 成绩表

## 快速开始

### 1. 环境准备

- JDK 1.8+
- Maven 3.6+（使用IntelliJ IDEA 系统会自动配置）
- MySQL 8.0+

### 2. 数据库配置

1. 创建数据库并导入数据：

```bash
mysql -u root -p < studentdatabase_final.sql
```

2. **修改数据库密码**：

编辑 `src/main/resources/application.yml`，将 `password` 改为你的 MySQL 密码：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/student_db?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8&allowPublicKeyRetrieval=true
    username: root
    password: 你的MySQL密码  # <-- 修改这里
```

### 3. 运行项目

```bash
# 方式一：Maven 命令
mvn spring-boot:run

# 方式二：打包后运行
mvn clean package
java -jar target/student-grade-management-1.0.0.jar
```

### 4. 访问系统

浏览器打开: http://localhost:8080

### 默认账号

| 角色 | 用户名 | 密码 |
|------|--------|------|
| 管理员 | admin | 123456 |
| 教务员 | educator | 123456 |
| 教师 | teacher001 | 123456 |
| 学生 | student001 | 123456 |

> 具体账号请查看 `studentdatabase_final.sql` 中的初始数据

## 项目结构

```
src/main/java/com/example/studentgrade/
├── config/          # 配置类（拦截器、WebMvc配置）
├── controller/      # 控制器
├── dao/             # MyBatis Mapper 接口
├── entity/          # 实体类
├── service/         # 业务逻辑层
└── StudentGradeApplication.java  # 启动类

src/main/resources/
├── mapper/          # MyBatis XML 映射文件
├── static/css/      # 静态资源
├── templates/       # Thymeleaf 模板
└── application.yml  # 配置文件
```

## 注意事项

1. 确保 MySQL 服务已启动
2. 确保数据库 `student_db` 已创建并导入初始数据
3. 如遇到中文乱码，请确保数据库和连接都使用 `utf8mb4` 编码

瓜兵们，记得给个star
