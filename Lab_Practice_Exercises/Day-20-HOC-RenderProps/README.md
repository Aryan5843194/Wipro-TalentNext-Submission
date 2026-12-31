# Day 20 — HOC and Render Props

**Name:** Aryan Singh  
**Roll Number:** 2300030048

## What I Learned

- **Higher Order Component (HOC):** a function that takes a component and returns a new component with extra behaviour. It helps reuse the same logic in many components.
- **Render Props:** a component shares its logic by calling a function passed as a child/prop. The parent decides how the data should look.
- **Difference:** HOC adds behaviour around a component. Render props gives data to a function, so rendering is more flexible. Today, custom hooks are also used for sharing logic.

## Exercises and Files

| Exercise | File in the app |
|---|---|
| `withLogger` HOC | `src/hoc/withLogger.jsx` |
| HOC wrapping StudentList and CourseList | `src/pages/PracticePage.jsx` |
| Render props example (search logic shared) | `src/components/RenderPropsDemo.jsx` |
| HOC vs render props comparison note | Same file, shown on the Practice page |

All files are inside `Day-15-to-23-React/student-react-app/`.

## How to Run

```bash
cd ../Day-15-to-23-React/student-react-app
npm install
npm run dev
```

Open `http://localhost:5173/practice` and scroll to "Day 20". Open the browser console (F12) to see the logger messages.

## Expected Output

- StudentList and CourseList appear inside dashed boxes labelled "withLogger → ...", and the console shows mount logs with props.
- The render props search filters the student list as I type.
- A note box explains HOC vs render props in simple words.
