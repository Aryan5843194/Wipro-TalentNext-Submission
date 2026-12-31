# Day 09 - Eureka Service Discovery and OpenFeign

Author: Aryan Singh (2300030048) - Wipro TalentNext Full Stack practice.

## What I did
Problem in Day 08: services need each other's IP and port. If a service moves,
calls break. Solution: Eureka is a phone book - every service registers its name
and address, and callers ask Eureka instead of hard-coding URLs.
- eureka-server on port 8761 (`@EnableEurekaServer`).
- All three services have the Eureka client dependency and `defaultZone` config,
  so they register themselves on startup.
- student-service calls course-service with OpenFeign: I only write an interface
  `CourseClient` with `@FeignClient(name = "course-service")`; Spring creates the
  HTTP call code. `@EnableFeignClients` is on the main class.
- LoadBalancer: if course-service runs 2 copies, Feign + LoadBalancer spread
  calls between them (round-robin by default). Start a second copy with
  `mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8092` to see both
  instances in Eureka.

## How to run
Start in this order (MySQL first):
1. `cd eureka-server && mvn spring-boot:run`  (wait for port 8761)
2. `cd student-service && mvn spring-boot:run`
3. `cd course-service && mvn spring-boot:run`
4. `cd marks-service && mvn spring-boot:run`

## Expected output
Open http://localhost:8761 - dashboard shows STUDENT-SERVICE, COURSE-SERVICE
and MARKS-SERVICE as UP. GET http://localhost:8081/api/students/courses returns
the course list fetched from course-service through Feign.
