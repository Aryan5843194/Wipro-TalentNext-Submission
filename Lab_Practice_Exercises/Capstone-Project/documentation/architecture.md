# Architecture - Capstone Student Management System

Name: Aryan Singh | ID: 2300030048

## Diagram

```mermaid
flowchart LR
    UI[Frontend<br/>React / Angular] -->|HTTP + JWT| GW[API Gateway<br/>8080]
    GW -->|/api/auth/** /api/students/**| SS[Student Service<br/>8081]
    GW -->|/api/courses/**| CS[Course Service<br/>8082]
    GW -->|/api/marks/**| MS[Marks Service<br/>8083]
    SS --- SDB[(student_db)]
    CS --- CDB[(course_db)]
    MS --- MDB[(marks_db)]
    SS -.register.-> EU[Eureka Server<br/>8761]
    CS -.register.-> EU
    MS -.register.-> EU
    GW -.discover.-> EU
    SS -->|student-events topic| KF[(Kafka<br/>9092)]
    KF -->|consume| MS
    MS -->|REST + circuit breaker| SS
```

## Modules

| Module | Port | Responsibility |
|---|---|---|
| eureka-server | 8761 | Service registry. Services register here, gateway finds them here. |
| api-gateway | 8080 | One entry point. Routes `/api/students/**` and `/api/auth/**` to student-service, `/api/courses/**` to course-service, `/api/marks/**` to marks-service using `lb://` load-balanced URIs. |
| student-service | 8081 | Student CRUD, registration, login, JWT issue/validation, role checks, Kafka producer. |
| course-service | 8082 | Course CRUD. |
| marks-service | 8083 | Marks CRUD, grade calculation, Kafka consumer, Resilience4J circuit breaker for student-service calls. |
| frontend | 3000/4200 | Login, registration, dashboard, course and marks pages. |
| database | 3306 | MySQL, one database per service. |

Inside each service the layers are: Controller (REST) -> Service (business
logic) -> Repository (Spring Data JPA) -> Entity (table mapping).

## Database tables

**students** (student_db): id, name, email (unique), password (BCrypt hash),
course, role (ADMIN/FACULTY/STUDENT)

**courses** (course_db): id, title, code (unique), credits, faculty_name

**marks** (marks_db): id, student_id, course_id, subject, marks_obtained,
total_marks, grade. student_id and course_id are plain IDs from the other
services - there is no foreign key across databases, which is normal in
microservices.

## Endpoints

| Method | Endpoint (via gateway 8080) | Role needed | Work |
|---|---|---|---|
| POST | /api/auth/register | public | Register, returns JWT |
| POST | /api/auth/login | public | Login, returns JWT |
| GET | /api/students | ADMIN, FACULTY | List students |
| GET | /api/students/{id} | ADMIN, FACULTY, STUDENT | One student |
| POST | /api/students | ADMIN | Create student |
| PUT | /api/students/{id} | ADMIN, FACULTY | Update student |
| DELETE | /api/students/{id} | ADMIN | Delete student |
| GET/POST | /api/courses | any (lab) | List / create course |
| GET/PUT/DELETE | /api/courses/{id} | any (lab) | One course / update / delete |
| GET/POST | /api/marks | any (lab) | List / add marks (grade auto) |
| GET | /api/marks/student/{studentId} | any (lab) | Marks of one student |
| GET | /api/marks/student/{studentId}/summary | any (lab) | Student info + marks (circuit breaker demo) |
| GET/PUT/DELETE | /api/marks/{id} | any (lab) | One marks record / update / delete |

Security note: full JWT + role security is implemented in student-service
(Spring Security, `JwtUtil`, `JwtAuthenticationFilter`, `SecurityConfig`,
`@PreAuthorize`). In a production system the same JWT check is also applied
at the gateway or in every service; here course/marks are kept open for lab
simplicity and this is stated honestly in the demo.

## Security flow

1. User registers/logs in -> password checked with BCrypt -> server returns JWT.
2. Frontend sends `Authorization: Bearer <token>` with every request.
3. `JwtAuthenticationFilter` reads the token, validates signature and expiry,
   loads the user and sets authentication with role `ROLE_ADMIN` etc.
4. `@PreAuthorize` on controller methods allows or blocks by role:
   no/invalid token = 401 Unauthorized, valid token but wrong role = 403 Forbidden.

## Kafka events

Topic: `student-events`. Producer: student-service. Consumer: marks-service
(group `marks-group`).

| Event | When | Example payload |
|---|---|---|
| STUDENT_REGISTERED | New registration | {"eventType":"STUDENT_REGISTERED","studentId":1,"email":"aryan@example.com"} |
| STUDENT_CREATED | Admin creates student | same shape |
| STUDENT_UPDATED | Student updated | same shape |
| STUDENT_DELETED | Student deleted | same shape |

The consumer logs the event. Extension point: send a welcome email/SMS
notification on STUDENT_REGISTERED (marked with a TODO in
`StudentEventConsumer`).

## Resilience4J circuit breaker

`marks-service` calls student-service in `StudentClient.getStudent()` with
`@CircuitBreaker(name = "studentService", fallbackMethod = "studentFallback")`.
Config in marks-service `application.properties`: sliding window 5 calls,
opens at 50% failures, stays open 10 seconds, then half-open trial calls.
When student-service is down, the fallback returns a clear message and the
marks part of the summary still works, so one failed service does not break
the whole request.
