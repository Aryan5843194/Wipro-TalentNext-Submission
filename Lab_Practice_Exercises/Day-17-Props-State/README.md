# Day 17 — Props and State

**Name:** Aryan Singh  
**Roll Number:** 2300030048

## What I Learned

- **Props** pass data from a parent component to a child component. Props are read-only.
- **State** (`useState`) stores data that can change. When state changes, React re-renders the UI automatically.

## Exercises and Files

| Exercise | File in the app |
|---|---|
| Pass id, name, department, marks as props | `src/components/StudentCard.jsx`, `src/components/StudentList.jsx`, `src/components/StudentDetails.jsx` |
| Counter with useState | `src/components/Counter.jsx` |
| Marks calculator (total, average, pass/fail) | `src/components/MarksCalculator.jsx` |
| Student search with state | `src/components/StudentSearch.jsx` (Students page) |

All files are inside `Day-15-to-23-React/student-react-app/`.

## How to Run

```bash
cd ../Day-15-to-23-React/student-react-app
npm install
npm run dev
```

Open `http://localhost:5173/practice` for the counter and marks calculator. Open `http://localhost:5173/students` for search.

## Expected Output

- Counter: clicking + / − changes the number on screen. Reset makes it 0.
- Marks calculator: changing Java/React/DBMS marks updates total, average and Pass/Fail immediately.
- Search: typing "Priya" or "CSE" filters the student cards as I type.
