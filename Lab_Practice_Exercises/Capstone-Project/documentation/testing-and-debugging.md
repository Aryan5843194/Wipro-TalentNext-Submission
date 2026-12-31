# Testing, Debugging and GenAI Use Notes

Name: Aryan Singh | ID: 2300030048

## 1. Unit tests (JUnit + Mockito)

Sample tests are included in each service under `src/test/java`:

- `StudentServiceTest` - getById found/not-found, create encodes password
  and publishes the Kafka event (repository, encoder and producer mocked).
- `CourseServiceTest` - getAll returns courses from the repository.
- `MarksServiceTest` - grade calculation (A/B/F) and grade set on create.

Run with `mvn test` inside a service folder. Mockito mocks the database, so
tests run fast without MySQL or Kafka. Test the service layer logic here;
controllers and security are tested through the API checklist below.

## 2. Security testing (authorized / unauthorized)

| Case | Request | Expected |
|---|---|---|
| No token | GET /api/students | 401 Unauthorized |
| Garbage/expired token | GET /api/students with Bearer abc | 401 |
| STUDENT token | GET /api/students | 403 (list is ADMIN/FACULTY) |
| STUDENT token | DELETE /api/students/1 | 403 Forbidden |
| FACULTY token | PUT /api/students/1 | 200 OK |
| ADMIN token | DELETE /api/students/1 | 204 No Content |
| Wrong password | POST /api/auth/login | 401/403, no token |
| Duplicate email | POST /api/auth/register twice | error, no second account |

## 3. API test checklist (Postman, through gateway 8080)

- [ ] Register new user -> 201 + token. Login -> 200 + token.
- [ ] Student CRUD with ADMIN token (create 201, update 200, delete 204).
- [ ] Course CRUD, including duplicate code case.
- [ ] Marks create with 92/100 -> grade A; marks > total should be caught
      by frontend validation (note as known backend check to add).
- [ ] GET /api/marks/student/{id} returns only that student's marks.
- [ ] GET /api/marks/student/{id}/summary works, and fallback message
      appears after stopping student-service.
- [ ] Invalid JSON / missing required field -> 400, not 500.
- [ ] Unknown ID (e.g. /api/courses/9999) -> error response, app stays up.

## 4. Frontend form tests

See the checklist in `frontend/README.md`: required fields, email format,
password length, duplicate email message, marks > total blocked, protected
routes redirect to login, role-based buttons, logout clears the token.

## 5. Debugging guide (common problems)

| Problem | First check |
|---|---|
| Service not in Eureka | Eureka started first? `defaultZone` URL correct? Wait 30 seconds. |
| Gateway returns 503 | Target service down or not yet registered in Eureka. |
| 401 on every call | Token missing/expired, header must be `Authorization: Bearer <token>` (space after Bearer). |
| 403 with valid token | Role does not match `@PreAuthorize` on that endpoint. |
| Login always fails | Password in DB must be BCrypt hash - register via API, do not insert plain password in SQL. |
| DB connection error | MySQL running? Database name, username, password in application.properties. |
| Kafka consumer silent | Kafka running on 9092? Topic name `student-events` same on both sides? Consumer group `marks-group`, `auto-offset-reset=earliest`. |
| Port already in use | Old instance still running - stop it or change `server.port`. |
| Circuit breaker always fallback | student-service down, or breaker still open - wait 10s for half-open. Check `/actuator/health`. |

Debugging steps I follow: read the first exception in the console (not the
last line), check which layer failed (controller/service/repository), test
the same call directly on the service port (8081) to separate gateway
problems from service problems, then check Eureka and DB state.

## 6. GenAI use notes

GenAI tools were used as a study and productivity aid in these ways, and the
final code was read, understood and tested by me:

- **Explanation:** asked for simple explanations of JWT flow, Eureka,
  circuit breaker states and Kafka producer/consumer before writing code.
- **Debugging:** pasted error messages (without any password/secret) to
  understand causes, then applied and verified the fix myself.
- **Test generation:** got ideas for unit test cases (found/not-found,
  grade boundaries), then wrote the JUnit/Mockito tests in the services.
- **Documentation:** drafted structure for README/architecture notes, then
  corrected ports, endpoints and table names to match my actual code.
- **Code review:** asked for a review checklist (validation, error handling,
  secrets in properties) and fixed the points that applied.

Rules followed: no secrets or personal data shared with the tool, no code
submitted that I cannot explain in viva, and every generated suggestion was
checked by running the service and the tests.
