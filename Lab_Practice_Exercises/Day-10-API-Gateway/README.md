# Day 10 - API Gateway

Author: Aryan Singh (2300030048) - Wipro TalentNext Full Stack practice.

## What I did
Clients should not remember ports 8081/8082/8083. The gateway is the single
entry point on port 8080. It reads the path, finds the service in Eureka
(`lb://` = load balanced) and forwards the request.
- /api/students/** -> student-service
- /api/courses/** -> course-service
- /api/marks/** -> marks-service
Gateway is also the right place later for security, logging and rate limiting.

## How to run
Start MySQL, then eureka-server (Day 09), the three services (Day 09), and last:
`cd api-gateway && mvn spring-boot:run`

## Expected output
All through port 8080 now:
GET http://localhost:8080/api/students
GET http://localhost:8080/api/courses
GET http://localhost:8080/api/marks
Route list: GET http://localhost:8080/actuator/gateway/routes
