# WTN Full Stack Practice

My name is Aryan Singh. My ID is 2300030048. I am a B.Tech CSE student at KL University.

This repository has my Wipro TalentNext hands-on lab practice. I used one Student Management System in the full practice, so backend, React and Angular all connect with the same idea. Each day folder has its own README. In that README I wrote what I did, how to run it and what output should come. Screenshots for each day will be added in the `screenshots` folder inside that day.

## Backend - Spring Boot and Microservices

| Day | Topic in the lab sheet | Folder |
|---|---|---|
| Day 01 | Spring REST API Fundamentals - Exercise 1 CRUD (done earlier, repo: student-management-api), Exercise 2 Postman testing | `Day-01-Spring-REST` |
| Day 02 | Spring Data JPA and MySQL - studentdb, entity, repository, custom methods findByDepartment / findByStudentName / findByMarksGreaterThan | `Day-02-Spring-Data-JPA` |
| Day 03 | JPA Advanced - pagination, sorting, One-to-One, One-to-Many, Many-to-Many, custom JPQL | `Day-03-JPA-Advanced` |
| Day 04 | Exception Handling and Validation - 3 custom exceptions, @ControllerAdvice, @Valid | `Day-04-Exception-Handling-Validation` |
| Day 05 | Spring Testing - JUnit, Mockito (@Mock, @InjectMocks, when, thenReturn, verify), MockMvc | `Day-05-Spring-Testing` |
| Day 06 | API Documentation using OpenAPI - Springdoc, Swagger UI | `Day-06-OpenAPI-Swagger` |
| Day 07 | Monolithic application - student, course, marks, department modules, architecture, monolith vs microservices | `Day-07-Monolith` |
| Day 08 | Convert Monolith into Microservices - student 8081, course 8082, marks 8083 | `Day-08-Microservices` |
| Day 09 | Netflix OSS and Spring Cloud - Eureka server, service registration, OpenFeign, LoadBalancer | `Day-09-Eureka-Feign` |
| Day 10 | Spring Cloud Gateway - routing /api/students/**, /api/courses/**, /api/marks/** | `Day-10-API-Gateway` |
| Day 11 | Circuit Breaker using Resilience4J - fallback, CLOSED / OPEN / HALF_OPEN | `Day-11-Resilience4J` |
| Day 12 | Event-Driven Microservices using Kafka - student-events topic, producer, consumer | `Day-12-Kafka` |
| Day 13 | GenAI and Backend Evaluation - test cases, exception explanation, SQL queries, code review | `Day-13-GenAI-Evaluation` |
| Day 14 | Backend Mini Project - Student Management Microservices Application | `Day-14-Backend-Mini-Project` |

Backend submission files:

- `postman/WTN-Student-Management.postman_collection.json` - Postman collection for all APIs
- `database/studentdb.sql` - MySQL database script with tables and sample data
- Architecture diagram is in `Day-14-Backend-Mini-Project/architecture.md` (Mermaid diagram)

## React JS

One React app is used for all React days: `Day-15-to-23-React/student-react-app`. Each day folder README tells which files to see for that day.

| Day | Topic in the lab sheet | Folder |
|---|---|---|
| Day 15 | Introduction to React and Project Setup - Vite app, Welcome component | `Day-15-React-Setup` |
| Day 16 | React Components and JSX - Header, Footer, StudentList, StudentDetails, StudentCard | `Day-16-React-Components` |
| Day 17 | Props and State - StudentCard props, counter, marks calculator, student search | `Day-17-Props-State` |
| Day 18 | Events, Refs and Lifecycle - onClick/onChange/onSubmit, useRef, lifecycle, useEffect | `Day-18-Events-Refs-Lifecycle` |
| Day 19 | Composable Components and Form Handling - controlled, uncontrolled, validation | `Day-19-Forms` |
| Day 20 | Higher Order Components and Render Props - withLogger | `Day-20-HOC-RenderProps` |
| Day 21 | Context API and React Router - auth context, protected routes | `Day-21-Context-Router` |
| Day 22 | Routing Transitions and NodeJS - nested/dynamic routing, Node http server JSON | `Day-22-Routing-NodeJS` |
| Day 23 | React Evaluation and Backend Integration - fetch CRUD with Spring Boot, loading and error | `Day-23-React-Backend-Integration` |

To run the React app:

```bash
cd Day-15-to-23-React/student-react-app
npm install
npm run dev
```

## TypeScript and Angular

| Day | Topic in the lab sheet | Folder |
|---|---|---|
| Day 24 | TypeScript Fundamentals - variables, types, arrays, functions, loops, Student class, inheritance, interfaces, student array | `Day-24-TypeScript` |
| Day 25 | Angular Overview and Angular CLI - Header, Footer, Home, Student components | `Day-25-Angular-CLI` |
| Day 26 | Angular Components and Data Binding - interpolation, property, event, two-way ngModel | `Day-26-Data-Binding` |
| Day 27 | Angular Directives and Pipes - @if/@for/@switch, ngClass, ngStyle, pipes, department filter | `Day-27-Directives-Pipes` |
| Day 28 | Nested Components - @Input, @Output, reusable StudentCard | `Day-28-Nested-Components` |
| Day 29 | Angular Lifecycle Methods - ngOnInit, ngOnChanges, ngOnDestroy and others | `Day-29-Lifecycle` |
| Day 30 | Angular Services and Dependency Injection - StudentService CRUD methods | `Day-30-Services-DI` |
| Day 31 | Angular Routing and REST API Integration - routes, HttpClient, loading and error | `Day-31-Routing-HttpClient` |
| Day 32 | Angular Forms - template-driven, reactive, validations | `Day-32-Forms` |
| Day 33 | Angular Material and Evaluation - toolbar, sidenav, table, paginator, sort, dialog, dashboard | `Day-33-Angular-Material` |

One Angular app is used for all Angular days: `Day-25-to-33-Angular/student-angular-app`.

## Capstone

`Capstone-Project` folder has the capstone exercises:

- Project setup and architecture - frontend, backend microservices, database tables, REST endpoints, Kafka events
- Backend microservices - student, course and marks services with Spring Data JPA and MySQL
- Microservices communication and security - Eureka, Gateway, Spring Security, JWT, roles Admin / Faculty / Student
- Frontend pages plan - login, registration, dashboard, course page, marks page
- Kafka integration and Resilience4J circuit breaker
- Testing, debugging and GenAI notes
- Final demonstration checklist and submission checklist in `Capstone-Project/documentation`

My individual capstone project is Banking and Financial Management System. Its GitHub repo is `Aryan5843194/banking-financial-management-system`. The capstone folder also explains how those skills connect with this student management capstone structure.

## Tech stack I used

- Backend: Java 17, Spring Boot, Spring Data JPA, Spring Cloud, Eureka, API Gateway, Resilience4J, Kafka, MySQL
- Frontend: React with Vite, Angular, TypeScript
- Testing: JUnit, Mockito, MockMvc, Postman
- Documentation: Springdoc OpenAPI / Swagger UI

## Note

All student data in this practice is sample data only. MySQL password in properties files is written as `root` for lab practice. Change it as per your system before running.
