# Day 19 — Forms in React

**Name:** Aryan Singh  
**Roll Number:** 2300030048

## What I Learned

- **Controlled form:** input values are stored in React state. React controls the form. Good for validation and live checking.
- **Uncontrolled form:** values are read from refs only when the form is submitted.
- Validation checks fields before accepting the form and shows error messages.

## Exercises and Files

| Exercise | File in the app |
|---|---|
| Controlled registration form (name, roll, email, department, gender) | `src/components/RegistrationForm.jsx` (`ControlledRegistrationForm`) |
| Validation + submitted details display | Same file — errors under fields, success box after submit |
| Uncontrolled registration form with refs | `src/components/RegistrationForm.jsx` (`UncontrolledRegistrationForm`) |

All files are inside `Day-15-to-23-React/student-react-app/`.

## How to Run

```bash
cd ../Day-15-to-23-React/student-react-app
npm install
npm run dev
```

Open `http://localhost:5173/practice` and scroll to "Day 19".

## Expected Output

- Submitting an empty or wrong form shows red error messages (for example, "Roll number must be 10 digits").
- Submitting correct details shows a green "Registration Successful" box with name, roll number, email, department and gender.
- The uncontrolled form shows the submitted details read from refs.
