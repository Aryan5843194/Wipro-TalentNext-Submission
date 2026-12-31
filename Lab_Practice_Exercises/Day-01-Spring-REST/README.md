# Day 01 - Spring REST (Exercise 1 and 2)

Author: Aryan Singh (2300030048) - Wipro TalentNext Full Stack practice.

## What I did
Exercise 1 (Spring REST basics) was already completed by me earlier in a separate
project (`student-management-api`): a Spring Boot app with `@RestController`,
`@GetMapping`, `@PostMapping`, `@PathVariable` and `@RequestBody`, tested locally.
So this folder does not repeat that code. It keeps the notes for Exercise 2 -
testing the REST APIs with Postman. See `postman-testing-notes.md` in this folder
and the ready-made collection in `../postman/`.

Concepts revised: REST = resources + HTTP methods (GET read, POST create,
PUT update, DELETE delete), status codes 200 OK, 201 Created, 400 Bad Request,
404 Not Found, 500 Server Error, JSON request/response bodies.

## How to run
1. Open the earlier Exercise 1 project and run `mvn spring-boot:run`.
2. Import `../postman/WTN-Student-Management.postman_collection.json` into Postman.
3. Send the requests in order: Create -> Get All -> Get By Id -> Update -> Delete.

## Expected output
Create returns 201 with the saved student JSON. Get returns 200 with a list. Wrong id returns 404.
