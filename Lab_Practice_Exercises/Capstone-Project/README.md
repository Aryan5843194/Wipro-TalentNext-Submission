# Capstone Project - Student Management System (Microservices)

**Name:** Aryan Singh
**ID:** 2300030048
**Program:** Wipro TalentNext Full Stack Lab Exercises - Capstone

A student management system built as microservices: students register and
login with JWT, courses are managed in one service, marks and grades in
another. All calls go through an API Gateway, services register in Eureka,
student events flow through Kafka, and a Resilience4J circuit breaker
protects calls between services.

## Modules and ports

| Module | Port | Work |
|---|---|---|
| eureka-server | 8761 | Service discovery |
| api-gateway | 8080 | Single entry point, routes by path |
| student-service | 8081 | Students, register/login, JWT security, Kafka producer |
| course-service | 8082 | Courses CRUD |
| marks-service | 8083 | Marks CRUD, grade, Kafka consumer, circuit breaker |
| frontend | - | React/Angular app plan (see frontend/README.md) |
| database | - | capstone.sql |
| documentation | - | Architecture, demo and submission checklists |

## How to run (order matters)

1. Start MySQL. Run `database/capstone.sql` (or let JPA create tables).
2. Start Kafka (Zookeeper + Kafka server) on localhost:9092.
3. Start `eureka-server` - open http://localhost:8761
4. Start `student-service`, `course-service`, `marks-service`.
   Check all three appear in the Eureka dashboard.
5. Start `api-gateway`. Now call everything through http://localhost:8080
6. Start the frontend and open it in the browser.

Each service: `cd <service-folder>` then `./mvnw spring-boot:run`
(or run the main class from the IDE).

## Quick test flow

```text
POST http://localhost:8080/api/auth/register
{ "name": "Aryan Singh", "email": "aryan@example.com",
  "password": "secret123", "course": "CSE", "role": "ADMIN" }
-> copy the token from the response

GET  http://localhost:8080/api/students
Header: Authorization: Bearer <token>
-> works with token, 401 without token
```

More detail: `documentation/architecture.md`,
`documentation/demo-checklist.md`, `documentation/testing-and-debugging.md`.

## Mapping to my Banking capstone

This capstone reuses the same skills as my individual Banking and Financial
Management System project (GitHub: Aryan5843194/banking-financial-management-system,
Java Spring Boot + React). There, one Spring Boot backend handled accounts,
transactions and budgets with a React frontend. Here the same ideas are split
into microservices: controller -> service -> repository layering, JPA entities,
REST endpoints and form-based frontend pages are the same, and the new parts
are the API Gateway, Eureka discovery, JWT role security, Kafka events and
the circuit breaker. So the Banking project proves the full-stack basics and
this capstone proves the microservices version of the same system.
