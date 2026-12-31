-- Capstone Project database script
-- Name: Aryan Singh, ID: 2300030048
-- Each microservice has its own database (database-per-service pattern).
-- JPA also creates tables automatically (ddl-auto=update); this script is
-- for manual setup and for showing the schema in the demo.

CREATE DATABASE IF NOT EXISTS student_db;
CREATE DATABASE IF NOT EXISTS course_db;
CREATE DATABASE IF NOT EXISTS marks_db;

USE student_db;
CREATE TABLE IF NOT EXISTS students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,   -- BCrypt hash, never plain text
    course VARCHAR(100),
    role VARCHAR(20) NOT NULL DEFAULT 'STUDENT'  -- ADMIN / FACULTY / STUDENT
);

USE course_db;
CREATE TABLE IF NOT EXISTS courses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(150) NOT NULL,
    code VARCHAR(30) NOT NULL UNIQUE,
    credits INT NOT NULL,
    faculty_name VARCHAR(100)
);

USE marks_db;
CREATE TABLE IF NOT EXISTS marks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,   -- ID from student-service (no cross-DB foreign key)
    course_id BIGINT NOT NULL,    -- ID from course-service
    subject VARCHAR(100) NOT NULL,
    marks_obtained DOUBLE NOT NULL,
    total_marks DOUBLE NOT NULL,
    grade VARCHAR(5)
);

-- Sample course data
USE course_db;
INSERT INTO courses (title, code, credits, faculty_name) VALUES
    ('Java Full Stack Development', 'JAVA101', 4, 'Faculty A'),
    ('Database Management Systems', 'DBMS201', 3, 'Faculty B'),
    ('Web Technologies', 'WEB301', 3, 'Faculty C');

-- Note: do not insert students with plain passwords here.
-- Register through POST /api/auth/register so the password is BCrypt-hashed.
-- Sample marks (after a student with id 1 and course id 1 exist):
-- USE marks_db;
-- INSERT INTO marks (student_id, course_id, subject, marks_obtained, total_marks, grade)
-- VALUES (1, 1, 'Java', 92, 100, 'A');
