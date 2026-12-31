# Frontend - Page Plan

The frontend for this capstone is the React app (or Angular app) built in the
frontend exercises of this lab. This folder holds the page plan that connects
that app to the capstone backend. All API calls go to the API Gateway:
`http://localhost:8080` - never directly to 8081/8082/8083.

## Pages

| Page | Route | What it does | API used |
|---|---|---|---|
| Login | /login | Email + password form. On success save JWT and go to dashboard. | POST /api/auth/login |
| Registration | /register | Name, email, password, course, role. Shows success/error message. | POST /api/auth/register |
| Dashboard | /dashboard | Welcome message with user email/role, links to courses and marks, logout button. Protected route. | - (uses saved token/role) |
| Course list | /courses | Table of courses. Add/edit/delete form (admin/faculty). | GET/POST/PUT/DELETE /api/courses |
| Marks | /marks | Marks table with subject, marks, total, grade. Add marks form. Search by student ID. | GET/POST/PUT/DELETE /api/marks, GET /api/marks/student/{id} |
| Students (admin) | /students | Student table for ADMIN/FACULTY roles. | GET /api/students |

## Rules to follow in the frontend code

1. **Token handling:** after login, save the token (localStorage for lab use).
   Send it in every request header: `Authorization: Bearer <token>`.
   On logout, remove the token and go back to /login.
2. **Protected routes:** if there is no token, /dashboard, /courses and
   /marks must redirect to /login.
3. **Role-based buttons:** hide Add/Edit/Delete buttons when the role does not
   allow it (example: STUDENT cannot delete). The backend still checks with
   `@PreAuthorize`, frontend hiding is only for better user experience.
4. **Form validation:** required fields, valid email format, password minimum
   6 characters, marks cannot be more than total marks. Show the error below
   the field, do not submit an invalid form.
5. **Error messages:** show a simple message for 401 (session expired, login
   again), 403 (no permission) and server-down cases. Never show a blank page.
6. **Loading state:** disable the submit button while the request is running
   so double-click does not create duplicate records.

## Frontend form test notes

Test each form manually (or with the framework test tools) for:

- [ ] Empty form submit shows "required" errors, no API call is made.
- [ ] Wrong email format (no @) shows email error.
- [ ] Password shorter than 6 characters shows password error.
- [ ] Correct login goes to dashboard; wrong password shows error message.
- [ ] Register with an already-used email shows "already registered" error.
- [ ] Marks form: marksObtained greater than totalMarks is blocked.
- [ ] Opening /dashboard without login redirects to /login.
- [ ] After logout, back button / direct URL does not open dashboard data.
- [ ] STUDENT role does not see Delete buttons; ADMIN role does.
