# Day 08 - Microservices

Author: Aryan Singh (2300030048) - Wipro TalentNext Full Stack practice.

## What I did
Split the Day 07 monolith into three independent services. Each has its own
pom.xml, port and database, and can be started/stopped alone:
- student-service: port 8081, database studentdb, /api/students
- course-service: port 8082, database coursedb, /api/courses
- marks-service: port 8083, database marksdb, /api/marks
Marks stores studentName as plain data (no foreign key to another service's DB) -
each service owns its data.

## How to run
Start MySQL. Open three terminals:
1. `cd student-service && mvn spring-boot:run`
2. `cd course-service && mvn spring-boot:run`
3. `cd marks-service && mvn spring-boot:run`

## Expected output
GET http://localhost:8081/api/students, http://localhost:8082/api/courses and
http://localhost:8083/api/marks each return their own list.
Stopping course-service does not stop student-service - that is the main benefit.
