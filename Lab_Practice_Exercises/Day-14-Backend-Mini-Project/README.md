# Day 14 - Backend Mini Project: Student Management System

Author: Aryan Singh (2300030048) - Wipro TalentNext Full Stack practice.

## What I did
This mini project assembles everything from Days 01-13 into one system:
a student management backend split into microservices, discovered through
Eureka, reached through one API Gateway, protected by a circuit breaker, and
publishing events to Kafka.

## Which folder has which part
| Part | Folder | Port |
|---|---|---|
| Student service (CRUD, search, pagination, validation, tests, Swagger) | Day-06 code + Day-11 student-service | 8081 |
| Course service | Day-09 course-service | 8082 |
| Marks service | Day-09 marks-service | 8083 |
| Eureka server | Day-09 eureka-server | 8761 |
| API Gateway | Day-10 api-gateway | 8080 |
| Circuit breaker + fallback | Day-11 student-service | - |
| Kafka producer/consumer | Day-12 | 8084 |
| Database script | ../database/studentdb.sql | MySQL 3306 |
| Postman collection | ../postman/ | - |

## Architecture
```mermaid
flowchart TD
    Client[Postman / Frontend] --> GW[API Gateway :8080]
    GW -->|lb://student-service| SS[Student Service :8081]
    GW -->|lb://course-service| CS[Course Service :8082]
    GW -->|lb://marks-service| MS[Marks Service :8083]
    SS -->|Feign + Circuit Breaker| CS
    SS --> SDB[(studentdb)]
    CS --> CDB[(coursedb)]
    MS --> MDB[(marksdb)]
    SS -.registers.-> EU[Eureka Server :8761]
    CS -.registers.-> EU
    MS -.registers.-> EU
    GW -.looks up.-> EU
    SS -->|student-events| K[Kafka :9092]
    K --> CON[Event Consumer - email/reports]
```

## Features checklist
- [x] Student CRUD with MySQL and Spring Data JPA
- [x] Custom queries: department, name search, marks filter, JPQL top students
- [x] Pagination and sorting
- [x] Relationships: OneToOne address, OneToMany department, ManyToMany courses
- [x] Validation + custom exceptions + global error handling
- [x] JUnit + Mockito unit tests and MockMvc controller tests
- [x] Swagger UI documentation
- [x] Microservices with separate databases
- [x] Eureka discovery, OpenFeign calls, LoadBalancer
- [x] API Gateway single entry point
- [x] Resilience4J circuit breaker with fallback
- [x] Kafka event publishing and consuming

## How to run
1. MySQL: run `../database/studentdb.sql`.
2. Kafka (optional): `cd ../Day-12-Kafka && docker compose up -d`
3. Eureka: `cd ../Day-09-Eureka-Feign/eureka-server && mvn spring-boot:run`
4. Services: student (Day-11 folder), course and marks (Day-09 folders).
5. Gateway: `cd ../Day-10-API-Gateway/api-gateway && mvn spring-boot:run`
6. Import the Postman collection and run the requests through port 8080.

## Expected output
GET http://localhost:8080/api/students returns the student list through the
gateway. http://localhost:8761 shows all services UP. Swagger UI on the student
service documents every endpoint. Stopping course-service gives the circuit
breaker fallback message instead of an error page.
