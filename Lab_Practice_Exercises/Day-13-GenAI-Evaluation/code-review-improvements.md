# Code Review - Improvements I Found

Author: Aryan Singh (2300030048)

Reviewing AI-generated / sample code for the student API, I checked these points:

1. **Field injection vs constructor injection**
   `@Autowired private StudentRepository repository;` works, but constructor
   injection is better: fields can be `final`, and unit tests can pass a mock
   without Spring. All my services use constructor injection.

2. **Returning entity directly from POST without status**
   Default status is 200. Create should return **201 Created**:
   `return new ResponseEntity<>(saved, HttpStatus.CREATED);`

3. **No validation**
   Accepting the entity directly allows blank names and marks = 500.
   Fixed with a `StudentRequest` DTO + `@Valid` (Day 04).

4. **RuntimeException for not-found**
   `throw new RuntimeException("not found")` gives HTTP 500. A custom
   `StudentNotFoundException` handled by `@RestControllerAdvice` gives 404
   with a clean JSON body.

5. **Password in application.properties**
   `root/root` is fine for local practice only. For real deployment use
   environment variables: `spring.datasource.password=${DB_PASSWORD}`.

6. **findAll() without pagination**
   Returns the full table - slow when data grows. Use `Pageable`
   (page/size/sortBy) like in Day 02.

7. **Missing @Transactional on multi-step updates**
   If update does 2 saves and the second fails, data becomes half-updated.
   Add `@Transactional` on such service methods.

8. **Infinite JSON recursion in relationships**
   Student -> courses -> students -> ... loops forever. Fixed with `@JsonIgnore`
   on the back-reference side (Day 03).

Improved create method combining the above:
```java
@PostMapping
public ResponseEntity<Student> create(@Valid @RequestBody StudentRequest request) {
    return new ResponseEntity<>(service.createStudent(request), HttpStatus.CREATED);
}
```
