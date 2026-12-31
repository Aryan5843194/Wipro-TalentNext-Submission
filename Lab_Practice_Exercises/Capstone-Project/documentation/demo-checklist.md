# Demo Checklist - 12 Points

Name: Aryan Singh | ID: 2300030048
Keep Postman, browser (Eureka + frontend), IDE consoles and MySQL ready
before starting. Start services in this order: MySQL, Kafka, Eureka,
student/course/marks services, gateway, frontend.

- [ ] **1. Eureka dashboard** - Open http://localhost:8761 and show
      STUDENT-SERVICE, COURSE-SERVICE, MARKS-SERVICE and API-GATEWAY
      registered as UP.
- [ ] **2. API Gateway routing** - Call `GET http://localhost:8080/api/courses`
      (only gateway port) and show the response comes from course-service.
- [ ] **3. Registration** - `POST /api/auth/register` with a new user, show
      201 response with JWT token, role and email.
- [ ] **4. Login** - `POST /api/auth/login` with correct password returns a
      token; wrong password is rejected.
- [ ] **5. Unauthorized test** - `GET /api/students` without token returns
      401. This proves the API is secured.
- [ ] **6. Authorized + role test** - Same call with ADMIN token returns the
      list. Then login as STUDENT and try `DELETE /api/students/{id}` -
      returns 403 Forbidden. Explain 401 vs 403.
- [ ] **7. Student CRUD** - Create, read, update, delete a student with the
      ADMIN token and show the change in the `students` table (password is
      a BCrypt hash, not plain text).
- [ ] **8. Course CRUD** - Add a course, list courses, update credits,
      delete the course through the gateway.
- [ ] **9. Marks + grade** - Add marks 92/100 for a student and show grade
      "A" is calculated automatically. Fetch `GET /api/marks/student/{id}`.
- [ ] **10. Kafka event flow** - Register a new student and show the
      marks-service console log: `Received student event:
      {"eventType":"STUDENT_REGISTERED",...}`. Explain producer, topic
      `student-events`, consumer group `marks-group`, and the notification
      extension point.
- [ ] **11. Circuit breaker fallback** - Call
      `GET /api/marks/student/1/summary` with ADMIN token (works), stop student-service,
      call again and show the fallback message while marks still load.
      Restart student-service.
- [ ] **12. Frontend flow** - Login page -> dashboard -> course page ->
      marks page in the browser. Show form validation (empty submit),
      protected route (logout, then open /dashboard directly), and that
      all network calls go to port 8080 with the Bearer token.
