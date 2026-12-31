# Submission Checklist

Name: Aryan Singh | ID: 2300030048

## Code

- [ ] All folders present: frontend, student-service, course-service,
      marks-service, api-gateway, eureka-server, database, documentation.
- [ ] Each service has pom.xml, main application class, controller, service,
      entity, repository and application.properties with correct port
      (8081 / 8082 / 8083, gateway 8080, Eureka 8761).
- [ ] No `target/` folders, `.class` files or IDE files committed.
- [ ] No real passwords or secrets in code. DB password and JWT secret are
      lab values in application.properties, noted as "change in real use".

## Working checks (run once before submitting)

- [ ] Eureka shows all services UP.
- [ ] Register + login return a JWT through the gateway (8080).
- [ ] Without token: 401. STUDENT role on admin action: 403.
- [ ] Student, course and marks CRUD work through the gateway.
- [ ] Registering a student prints the Kafka event in marks-service log.
- [ ] Stopping student-service shows circuit breaker fallback message.
- [ ] Unit tests pass: `mvn test` in student-service, course-service,
      marks-service.
- [ ] Frontend login, dashboard, course and marks pages open and work.

## Documentation

- [ ] README.md with modules, ports and run order.
- [ ] documentation/architecture.md (diagram, tables, endpoints, Kafka).
- [ ] documentation/demo-checklist.md (12 demo points).
- [ ] documentation/testing-and-debugging.md.
- [ ] database/capstone.sql matches the entity fields.
- [ ] Name and ID written on README and documentation files.

## Viva preparation

- [ ] Can explain: why microservices, what Eureka and gateway do, JWT flow,
      401 vs 403, Kafka producer/consumer, circuit breaker states
      (closed/open/half-open), database-per-service, and one honest
      limitation (course/marks services do not check JWT yet in this lab).
