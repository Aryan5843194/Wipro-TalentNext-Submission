# Day 03 - JPA Advanced (Relationships and JPQL)

Author: Aryan Singh (2300030048) - Wipro TalentNext Full Stack practice.

## What I did
Extended Day 02 with entity relationships:
- OneToOne: Student - Address (one student, one address).
- OneToMany: Department - Students (Student has @ManyToOne departmentInfo).
- ManyToMany: Students - Courses, join table `student_course`.
- `@JsonIgnore` on back-references stops infinite JSON loops.
- Custom JPQL in repository: `findTopStudents` (department + minimum marks,
  sorted by marks) and a COUNT query. JPQL uses entity and field names, not tables.
- Endpoint: `GET /api/students/top?department=CSE&minMarks=60`.

## How to run
1. Start MySQL and create the database: `CREATE DATABASE studentdb;`
   (Or keep `createDatabaseIfNotExist=true` in the URL and it is created for you.)
2. Check username/password in `src/main/resources/application.properties`.
3. Run: `mvn spring-boot:run`
4. Test the APIs in Postman (collection is in the `postman/` folder at repo root).

## Expected output
Hibernate creates tables students, address, departments, courses, student_course.
GET /api/students/top?department=CSE&minMarks=60 returns CSE students with
marks >= 60, highest marks first.
