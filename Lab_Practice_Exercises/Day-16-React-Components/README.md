# Day 16 — React Components

**Name:** Aryan Singh  
**Roll Number:** 2300030048

## What I Learned

- A component is a small, reusable piece of UI.
- We split a page into components like Header, Footer and cards.
- A list component uses `map()` to show many records.
- Each item in a list needs a unique `key`.

## Exercises and Files

| Exercise | File in the app |
|---|---|
| Header component | `src/components/Header.jsx` |
| Footer component | `src/components/Footer.jsx` |
| Student card component | `src/components/StudentCard.jsx` |
| Student list with 5 records | `src/components/StudentList.jsx` + `src/data/students.js` |
| Student details component | `src/components/StudentDetails.jsx` |
| Course list component | `src/components/CourseList.jsx` |

All files are inside `Day-15-to-23-React/student-react-app/`.

## How to Run

```bash
cd ../Day-15-to-23-React/student-react-app
npm install
npm run dev
```

Open `http://localhost:5173`. See the header on top, 5 student cards on the home page, and the footer at the bottom. Click "View details" on any card to see the details component.

## Expected Output

A clean page with navigation header, five student cards (name, ID, department, marks, pass badge and marks bar), and a footer with my name and roll number.
