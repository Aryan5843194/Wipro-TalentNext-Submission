# Day 02 - Spring Data JPA

Author: Aryan Singh (2300030048) - Wipro TalentNext Full Stack practice.

## What I did
Built the student management app with Spring Data JPA and MySQL.
- `Student` entity: studentId, studentName, department, email, marks.
- `StudentRepository extends JpaRepository` - save/findAll/findById/delete come free.
- Custom derived methods: `findByDepartment`, `findByStudentName`,
  `findByMarksGreaterThan`. Spring creates the SQL from the method name.
- Pagination and sorting: `GET /api/students?page=0&size=5&sortBy=marks`.
- `application.properties` connects to MySQL `studentdb`; H2 fallback is commented.

## How to run
1. Start MySQL and create the database: `CREATE DATABASE studentdb;`
   (Or keep `createDatabaseIfNotExist=true` in the URL and it is created for you.)
2. Check username/password in `src/main/resources/application.properties`.
3. Run: `mvn spring-boot:run`
4. Test the APIs in Postman (collection is in the `postman/` folder at repo root).

## Expected output
POST /api/students with
`{"studentName":"Aryan Singh","department":"CSE","email":"aryan@example.com","marks":85}`
returns 201 and the saved student with a generated studentId.
GET /api/students/department/CSE returns only CSE students.
In MySQL, `SELECT * FROM students;` shows the same rows.
