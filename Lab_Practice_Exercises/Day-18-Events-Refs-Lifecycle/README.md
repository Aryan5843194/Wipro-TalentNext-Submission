# Day 18 — Events, Refs and Lifecycle

**Name:** Aryan Singh  
**Roll Number:** 2300030048

## What I Learned

- **Events:** `onClick` for buttons, `onChange` for inputs, `onSubmit` for forms. `event.preventDefault()` stops page reload on submit.
- **useRef:** gives direct access to a DOM element — to focus an input, read its value, or change an element.
- **Lifecycle (class):** `componentDidMount`, `componentDidUpdate`, `componentWillUnmount`.
- **useEffect:** the hooks way — `useEffect(fn, [])` is like mount, `useEffect(fn, [count])` is like update, and the cleanup function is like unmount.

## Exercises and Files

| Exercise | File in the app |
|---|---|
| onClick / onChange / onSubmit demo | `src/components/EventsDemo.jsx` |
| useRef focus, read value, change DOM | `src/components/RefDemo.jsx` |
| Class lifecycle example | `src/components/LifecycleDemo.jsx` (`LifecycleClassDemo`) |
| useEffect equivalent | `src/components/LifecycleDemo.jsx` (`LifecycleHooksDemo`) |

All files are inside `Day-15-to-23-React/student-react-app/`.

## How to Run

```bash
cd ../Day-15-to-23-React/student-react-app
npm install
npm run dev
```

Open `http://localhost:5173/practice` and scroll to "Day 18". Open the browser console (F12) to see lifecycle logs.

## Expected Output

- Clicking the button shows "Button clicked successfully!".
- Typing shows live text; submitting shows the submitted name without page reload.
- "Focus Input" puts the cursor in the input. "Read Value" shows the typed value. "Change Box" changes the box text and colour.
- Lifecycle cards show mount messages; clicking "Update State" logs updates in the console.
