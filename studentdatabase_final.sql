-- =============================================
-- Student Grade Management System Database
-- =============================================

SET NAMES utf8mb4;
SET CHARACTER SET utf8mb4;

DROP DATABASE IF EXISTS student_db;
CREATE DATABASE student_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE student_db;

-- 1. Department Table
CREATE TABLE department (
    id INT PRIMARY KEY AUTO_INCREMENT,
    dept_name VARCHAR(100) NOT NULL,
    dept_code VARCHAR(20) NOT NULL UNIQUE,
    description VARCHAR(200),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 2. Major Table
CREATE TABLE major (
    id INT PRIMARY KEY AUTO_INCREMENT,
    major_name VARCHAR(100) NOT NULL,
    major_code VARCHAR(20) NOT NULL UNIQUE,
    dept_id INT NOT NULL,
    description VARCHAR(200),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (dept_id) REFERENCES department(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 3. Class Table
CREATE TABLE clazz (
    id INT PRIMARY KEY AUTO_INCREMENT,
    class_name VARCHAR(100) NOT NULL,
    class_code VARCHAR(20) NOT NULL UNIQUE,
    major_id INT NOT NULL,
    grade_year INT NOT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (major_id) REFERENCES major(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 4. User Table
CREATE TABLE sys_user (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    real_name VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL,
    gender VARCHAR(10),
    phone VARCHAR(20),
    email VARCHAR(50),
    dept_id INT,
    class_id INT,
    status INT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (dept_id) REFERENCES department(id),
    FOREIGN KEY (class_id) REFERENCES clazz(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 5. Course Table
CREATE TABLE course (
    id INT PRIMARY KEY AUTO_INCREMENT,
    course_name VARCHAR(100) NOT NULL,
    course_code VARCHAR(20) NOT NULL UNIQUE,
    credit DECIMAL(3,1) NOT NULL,
    hours INT NOT NULL,
    teacher_id INT,
    dept_id INT,
    semester VARCHAR(20),
    max_students INT DEFAULT 100,
    current_students INT DEFAULT 0,
    description VARCHAR(500),
    status INT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (teacher_id) REFERENCES sys_user(id),
    FOREIGN KEY (dept_id) REFERENCES department(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 6. Student Course Table
CREATE TABLE student_course (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    select_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    status INT DEFAULT 1,
    UNIQUE KEY uk_student_course (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES sys_user(id),
    FOREIGN KEY (course_id) REFERENCES course(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 7. Grade Table
CREATE TABLE grade (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    score DECIMAL(5,2),
    grade_point DECIMAL(3,2),
    grade_level VARCHAR(20),
    exam_type VARCHAR(20) DEFAULT 'Final',
    remark VARCHAR(200),
    record_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_student_course_grade (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES sys_user(id),
    FOREIGN KEY (course_id) REFERENCES course(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================
-- Insert Test Data
-- =============================================

-- Departments
INSERT INTO department (dept_name, dept_code, description) VALUES
('Computer Science', 'CS', 'Computer Science Department'),
('Electronic Engineering', 'EE', 'Electronic Engineering Department'),
('Mathematics', 'MATH', 'Mathematics Department');

-- Majors
INSERT INTO major (major_name, major_code, dept_id, description) VALUES
('Software Engineering', 'SE', 1, 'Software Development'),
('Computer Science', 'CST', 1, 'CS Theory and Application'),
('Artificial Intelligence', 'AI', 1, 'AI and Machine Learning'),
('Electronic Information', 'EIE', 2, 'Electronic Systems'),
('Applied Mathematics', 'AM', 3, 'Math Theory and Application');

-- Classes
INSERT INTO clazz (class_name, class_code, major_id, grade_year) VALUES
('SE-2101', 'SE2101', 1, 2021),
('SE-2102', 'SE2102', 1, 2021),
('CST-2101', 'CST2101', 2, 2021),
('AI-2101', 'AI2101', 3, 2021);

-- Users (password: 123456)
INSERT INTO sys_user (username, password, real_name, role, gender, phone, dept_id, class_id) VALUES
('admin', '123456', 'Administrator', 'ADMIN', 'Male', '13800000000', NULL, NULL),
('educator001', '123456', 'Li Educator', 'EDUCATOR', 'Female', '13800000001', 1, NULL),
('teacher001', '123456', 'Zhang Teacher', 'TEACHER', 'Male', '13800000002', 1, NULL),
('teacher002', '123456', 'Wang Teacher', 'TEACHER', 'Female', '13800000003', 1, NULL),
('teacher003', '123456', 'Liu Teacher', 'TEACHER', 'Male', '13800000004', 2, NULL),
('2021001001', '123456', 'Zhang San', 'STUDENT', 'Male', '13900000001', 1, 1),
('2021001002', '123456', 'Li Si', 'STUDENT', 'Female', '13900000002', 1, 1),
('2021001003', '123456', 'Wang Wu', 'STUDENT', 'Male', '13900000003', 1, 2),
('2021001004', '123456', 'Zhao Liu', 'STUDENT', 'Female', '13900000004', 1, 3);

-- Courses
INSERT INTO course (course_name, course_code, credit, hours, teacher_id, dept_id, semester, max_students, description) VALUES
('Database Principles', 'DB001', 3.0, 48, 3, 1, '2024-2025-1', 60, 'Database Theory and SQL'),
('Java Programming', 'JAVA001', 3.5, 56, 3, 1, '2024-2025-1', 50, 'Java Language Programming'),
('Data Structures', 'DS001', 4.0, 64, 4, 1, '2024-2025-1', 60, 'Data Structures and Algorithms'),
('Operating Systems', 'OS001', 3.5, 56, 4, 1, '2024-2025-1', 55, 'OS Principles and Design'),
('Computer Networks', 'NET001', 3.0, 48, 5, 2, '2024-2025-1', 50, 'Network Basics and Protocols');

-- Student Course Selections
INSERT INTO student_course (student_id, course_id) VALUES
(6, 1), (6, 2), (6, 3),
(7, 1), (7, 2), (7, 4),
(8, 1), (8, 3), (8, 5),
(9, 2), (9, 4), (9, 5);

-- Grades
INSERT INTO grade (student_id, course_id, score, grade_point, grade_level) VALUES
(6, 1, 92.5, 4.0, 'Excellent'),
(6, 2, 85.0, 3.5, 'Good'),
(6, 3, 78.0, 2.8, 'Medium'),
(7, 1, 88.0, 3.8, 'Good'),
(7, 2, 91.0, 4.0, 'Excellent'),
(8, 1, 75.0, 2.5, 'Medium'),
(8, 3, 82.0, 3.2, 'Good');

SELECT 'Database initialization completed!' AS message;
