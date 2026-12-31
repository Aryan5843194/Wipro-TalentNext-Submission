# Exception Explanation and Debugging

Author: Aryan Singh (2300030048)

## The error
```
org.springframework.dao.DataIntegrityViolationException: could not execute statement
[Duplicate entry 'aryan@example.com' for key 'students.email']
    at com.aryan.student.service.StudentService.createStudent(StudentService.java:31)
    at com.aryan.student.controller.StudentController.create(StudentController.java:38)
Caused by: java.sql.SQLIntegrityConstraintViolationException: Duplicate entry ...
```

## What it means, in simple words
The `email` column in the `students` table is UNIQUE. I tried to insert a second
student with the same email, so MySQL rejected the insert. Spring wrapped the
SQL error as DataIntegrityViolationException. The top lines tell me my code path
(controller -> service line 31); the "Caused by" line tells me the real reason.

## How I debugged it
1. Read the last "Caused by" line first - duplicate email, not a code crash.
2. Checked the table: `SELECT email, COUNT(*) FROM students GROUP BY email;`
3. Checked the entity: `@Column(unique = true)` on email - correct, keep it.
4. Fix in service layer: check `repository.existsByEmail(...)` before saving and
   throw `DuplicateEmailException`, which the GlobalExceptionHandler turns into
   a clean 400 response instead of a 500 stack trace (done in Day 04).

## Other exceptions I now recognise
- NullPointerException: using an object that is null - check the line number.
- MethodArgumentNotValidException: @Valid failed - read the field messages.
- BeanCreationException / "Port 8080 was already in use": another app is running;
  stop it or change server.port.
- Table 'studentdb.students' doesn't exist: wrong database or ddl-auto off.
