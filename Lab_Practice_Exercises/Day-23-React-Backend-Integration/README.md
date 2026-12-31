# Day 23 — React and Backend Integration

**Name:** Aryan Singh  
**Roll Number:** 2300030048

## What I Learned

- React talks to the backend using `fetch()` and REST APIs.
- CRUD mapping: Create = `POST`, Read = `GET`, Update = `PUT`, Delete = `DELETE`.
- While data is loading, show a loading message. If the server is down, show a clear error message.
- In microservices, React can call the backend through an **API gateway** (for example `http://localhost:8080/api/students`). Only the base URL changes; the fetch code stays the same.

## Exercises and Files

| Exercise | File in the app |
|---|---|
| Backend CRUD page (GET/POST/PUT/DELETE with fetch) | `src/pages/BackendStudentsPage.jsx` |
| API URL `http://localhost:8080/students` + gateway note | Same file, top comments |
| Loading, error and search states | Same file |
| Route for the page | `src/App.jsx` (`/backend`) |

App files are inside `../Day-15-to-23-React/student-react-app/`.

## How to Run

1. First start the backend service so it runs on port 8080 with a `/students` API (for example, the Spring Boot student service from the backend exercises).
2. Then start React:

```bash
cd ../Day-15-to-23-React/student-react-app
npm install
npm run dev
```

3. Open `http://localhost:5173/backend`.

## Expected Output

- If the backend is running: student cards load from the API. I can add a student (POST), edit (PUT), delete (DELETE) and search by name/department. Success messages appear after each operation.
- If the backend is not running: a clear error message appears — "Could not connect to the backend. Start the backend server on port 8080, then click Reload." This is expected behaviour, not an app crash.
