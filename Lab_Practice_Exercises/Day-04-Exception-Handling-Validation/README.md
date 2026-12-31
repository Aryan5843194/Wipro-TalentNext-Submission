# Day 04 - Exception Handling and Validation

Author: Aryan Singh (2300030048) - Wipro TalentNext Full Stack practice.

## What I did
Extended Day 03 so bad input gives clean error messages, not stack traces:
- `StudentRequest` DTO with `@NotBlank`, `@Email`, `@Min(0)`, `@Max(100)`;
  controller uses `@Valid`.
- Three custom exceptions: `StudentNotFoundException` (404),
  `DuplicateEmailException` (400), `InvalidMarksException` (400).
- `GlobalExceptionHandler` with `@RestControllerAdvice` catches all of them,
  plus validation errors, and returns one `ErrorResponse` JSON shape.

## How to run
1. Start MySQL and create the database: `CREATE DATABASE studentdb;`
   (Or keep `createDatabaseIfNotExist=true` in the URL and it is created for you.)
2. Check username/password in `src/main/resources/application.properties`.
3. Run: `mvn spring-boot:run`
4. Test the APIs in Postman (collection is in the `postman/` folder at repo root).

## Expected output
GET /api/students/999 ->
`{"timestamp":"...","status":404,"error":"Not Found","message":"Student not found with id: 999"}`
POST with email "abc" or marks 150 -> 400 with the validation message.
POST with an email that already exists -> 400 "Email already exists".
