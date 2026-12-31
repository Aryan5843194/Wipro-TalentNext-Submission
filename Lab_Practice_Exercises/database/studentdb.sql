-- Wipro TalentNext practice database
-- Author: Aryan Singh (2300030048)
-- Run in MySQL:  mysql -u root -p < studentdb.sql
CREATE DATABASE IF NOT EXISTS studentdb;
USE studentdb;

CREATE TABLE IF NOT EXISTS departments (
    department_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    department_name VARCHAR(100) NOT NULL
);
CREATE TABLE IF NOT EXISTS address (
    address_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    city VARCHAR(100), state VARCHAR(100), pincode VARCHAR(10)
);
CREATE TABLE IF NOT EXISTS students (
    student_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    marks INT NOT NULL,
    address_id BIGINT,
    department_id BIGINT,
    FOREIGN KEY (address_id) REFERENCES address(address_id),
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);
CREATE TABLE IF NOT EXISTS courses (
    course_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    course_code VARCHAR(20) NOT NULL UNIQUE
);
CREATE TABLE IF NOT EXISTS student_course (
    student_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);
CREATE TABLE IF NOT EXISTS marks (
    marks_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    subject VARCHAR(100) NOT NULL,
    score INT NOT NULL
);

INSERT INTO departments (department_name) VALUES ('CSE'), ('ECE'), ('MECH');
INSERT INTO address (city, state, pincode) VALUES
    ('Bengaluru', 'Karnataka', '560076'),
    ('Hyderabad', 'Telangana', '500001'),
    ('Dhanbad', 'Jharkhand', '826001');
INSERT INTO students (student_name, department, email, marks, address_id, department_id) VALUES
    ('Aryan Singh', 'CSE', 'aryan@example.com', 85, 1, 1),
    ('Rahul Kumar', 'CSE', 'rahul@example.com', 72, 2, 1),
    ('Priya Sharma', 'ECE', 'priya@example.com', 91, 3, 2),
    ('Sneha Reddy', 'CSE', 'sneha@example.com', 64, NULL, 1),
    ('Arjun Patel', 'MECH', 'arjun@example.com', 58, NULL, 3);
INSERT INTO courses (course_name, course_code) VALUES
    ('Java Full Stack', 'JAVA101'), ('Spring Boot', 'SPRING201'), ('React', 'REACT301');
INSERT INTO student_course (student_id, course_id) VALUES (1,1), (1,2), (2,1), (3,3), (4,2);
INSERT INTO marks (student_name, subject, score) VALUES
    ('Aryan Singh', 'Spring Boot', 92), ('Aryan Singh', 'Java', 88),
    ('Priya Sharma', 'Digital Circuits', 95);

-- Sample queries (more in Day-13-GenAI-Evaluation/sql-queries.sql)
SELECT * FROM students ORDER BY marks DESC;
SELECT * FROM students WHERE department = 'CSE';
SELECT * FROM students WHERE marks > 60;
SELECT s.student_name, c.course_name
FROM students s
JOIN student_course sc ON s.student_id = sc.student_id
JOIN courses c ON sc.course_id = c.course_id;
