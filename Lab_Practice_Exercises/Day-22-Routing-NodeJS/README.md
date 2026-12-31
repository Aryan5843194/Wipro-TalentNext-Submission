# Day 22 — Nested/Dynamic Routing and Node.js Basics

**Name:** Aryan Singh  
**Roll Number:** 2300030048

## Part 1: Routing in React

- **Nested routing:** a route inside another route. `/students/:id` is nested inside `/students`, and `<Outlet />` shows the child page.
- **Dynamic routing:** `:id` is a URL parameter. `useParams()` reads it, so one page works for every student.

| Exercise | File in the app |
|---|---|
| Nested route setup | `src/App.jsx` (`/students` with child `:id`) |
| Outlet in parent page | `src/pages/StudentsPage.jsx` |
| Dynamic page with useParams | `src/pages/StudentDetailPage.jsx` |

App files are inside `../Day-15-to-23-React/student-react-app/`.

Run the React app and open `http://localhost:5173/students`, then click "View details" — the URL becomes like `/students/1` and that student's details appear below the list.

## Part 2: Node.js Basics

| Topic | Simple meaning |
|---|---|
| Modules | Small files that export and import code. Built-in examples: `http`, `fs`, `path`. We load them with `require()`. |
| Buffers | Temporary memory for binary data. Network/file data arrives as Buffer chunks. `Buffer.concat(chunks).toString()` joins them into text. |
| Streams | Data flows piece by piece instead of all at once. `req` is a readable stream (`req.on('data', ...)`), `res` is a writable stream. |
| fs module | File system module. `fs.readFile()` reads a file, `fs.writeFile()` writes a file. |

## Exercise: Node HTTP Server

`server.js` in this folder is a simple server made with the `http` module (no framework). It returns student data as JSON and also shows streams, Buffers and the `fs` module.

## How to Run

```bash
cd Day-22-Routing-NodeJS
node server.js
```

Then open in the browser:

- `http://localhost:3000/` — welcome message JSON
- `http://localhost:3000/students` — all 5 students JSON
- `http://localhost:3000/students/1` — one student JSON
- `http://localhost:3000/readme` — this README file read using `fs`

Press `Ctrl + C` to stop the server.

## Expected Output

The terminal shows "Server is running at http://localhost:3000". The browser shows student data in JSON format, for example my record with roll number 2300030048 for `/students/1`. A wrong ID like `/students/99` shows `{"error": "Student not found"}`.
