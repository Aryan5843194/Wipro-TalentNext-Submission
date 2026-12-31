-- Day 13: SQL queries verified against database/studentdb.sql schema
-- Tables: students(student_id, student_name, department, email, marks, address_id, department_id)
--         address(address_id, city, state, pincode)
--         departments(department_id, department_name)
--         courses(course_id, course_name, course_code)
--         student_course(student_id, course_id)
--         marks(marks_id, student_name, subject, score)
USE studentdb;

-- 1. All CSE students, highest marks first
SELECT student_id, student_name, email, marks
FROM students WHERE department = 'CSE' ORDER BY marks DESC;

-- 2. Students with marks greater than 60 (same as findByMarksGreaterThan)
SELECT student_name, department, marks FROM students WHERE marks > 60;

-- 3. Average marks per department
SELECT department, COUNT(*) AS total_students, ROUND(AVG(marks), 2) AS avg_marks
FROM students GROUP BY department;

-- 4. Student with address (OneToOne join)
SELECT s.student_name, a.city, a.state, a.pincode
FROM students s JOIN address a ON s.address_id = a.address_id;

-- 5. Students and their courses (ManyToMany join through student_course)
SELECT s.student_name, c.course_name, c.course_code
FROM students s
JOIN student_course sc ON s.student_id = sc.student_id
JOIN courses c ON sc.course_id = c.course_id
ORDER BY s.student_name;

-- 6. Department-wise student count (OneToMany join)
SELECT d.department_name, COUNT(s.student_id) AS total_students
FROM departments d LEFT JOIN students s ON s.department_id = d.department_id
GROUP BY d.department_name;

-- 7. Topper of each department using a subquery
SELECT student_name, department, marks FROM students s
WHERE marks = (SELECT MAX(marks) FROM students WHERE department = s.department);

-- 8. Pagination: page 2, 5 rows per page
SELECT * FROM students ORDER BY student_id LIMIT 5 OFFSET 5;
