# Day 05 - Spring Testing (JUnit and Mockito)

Author: Aryan Singh (2300030048) - Wipro TalentNext Full Stack practice.

## What I did
Same app as Day 04, now with tests in `src/test/java`:
- `StudentServiceTest`: `@Mock` repository, `@InjectMocks` service,
  `when(...).thenReturn(...)` to fake DB answers, `verify(...)` to check calls,
  `assertThrows` for not-found and duplicate-email cases.
- `StudentControllerTest`: `@WebMvcTest` + `MockMvc` - calls the URLs without
  starting a real server; checks status codes and JSON fields with `jsonPath`.
  Invalid email must return 400.

## How to run
Tests do not need MySQL because the repository is mocked.
Run all tests: `mvn test`
Run one class: `mvn -Dtest=StudentServiceTest test`

## Expected output
`Tests run: 7, Failures: 0, Errors: 0` and `BUILD SUCCESS`.
