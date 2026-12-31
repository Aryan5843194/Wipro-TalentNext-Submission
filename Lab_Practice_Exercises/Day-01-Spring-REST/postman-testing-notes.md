# Exercise 2 - Testing REST APIs with Postman

Author: Aryan Singh (2300030048)

## Steps I followed
1. Started the Spring Boot app (port 8080).
2. In Postman: Import -> selected `WTN-Student-Management.postman_collection.json`.
3. For POST/PUT: Body tab -> raw -> JSON, then pasted the student JSON.
4. Checked status code and response body for every request.
5. Saved good examples with "Save Response" so I can compare later.

## Requests tested
| Method | URL | Expected |
|---|---|---|
| POST | /api/students | 201 Created, student JSON with id |
| GET | /api/students?page=0&size=5&sortBy=marks | 200, paged list |
| GET | /api/students/1 | 200, one student |
| GET | /api/students/999 | 404, error JSON |
| PUT | /api/students/1 | 200, updated student |
| DELETE | /api/students/1 | 200, "Student deleted successfully" |
| GET | /api/students/department/CSE | 200, CSE students |
| GET | /api/students/search?name=aryan | 200, matching students |
| GET | /api/students/marks/60 | 200, marks greater than 60 |

## Common mistakes I noted
- Forgetting `Content-Type: application/json` gives 415 Unsupported Media Type.
- Sending marks as text ("85") instead of number (85) can give 400.
- App not running gives "Could not send request" in Postman - check the console first.
