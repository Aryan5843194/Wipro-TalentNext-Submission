# Sample Test Cases - Student Management API

Author: Aryan Singh (2300030048)

| # | Test case | Input | Expected result |
|---|---|---|---|
| 1 | Create valid student | name Aryan Singh, CSE, aryan@example.com, 85 | 201, student with id |
| 2 | Create with blank name | name "" | 400, "Student name is required" |
| 3 | Create with wrong email | email "aryan@" | 400, "Email format is not valid" |
| 4 | Create with marks 150 | marks 150 | 400, "Marks cannot be more than 100" |
| 5 | Create with marks -5 | marks -5 | 400, "Marks cannot be less than 0" |
| 6 | Create duplicate email | same email twice | 400, "Email already exists" |
| 7 | Get existing student | GET /api/students/1 | 200, student JSON |
| 8 | Get missing student | GET /api/students/999 | 404, "Student not found with id: 999" |
| 9 | Pagination | GET /api/students?page=0&size=2 | 200, only 2 students + totalPages |
| 10 | Sorting | GET /api/students?sortBy=marks | 200, marks in ascending order |
| 11 | Search by department | GET /api/students/department/CSE | 200, only CSE students |
| 12 | Marks filter | GET /api/students/marks/60 | 200, all marks > 60 |
| 13 | Update student | PUT /api/students/1 marks 90 | 200, marks = 90 |
| 14 | Delete student | DELETE /api/students/1, then GET same id | 200, then 404 |

How I checked AI-generated tests: every expected status code above was matched
with the controller and GlobalExceptionHandler code (201 create, 404 not found,
400 validation/duplicate). A test expecting 200 for create would be wrong here.
