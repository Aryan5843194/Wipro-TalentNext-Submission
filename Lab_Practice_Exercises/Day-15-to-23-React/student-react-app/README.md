# Student React App

**Name:** Aryan Singh  
**Roll Number:** 2300030048

This is my React practice application for the Wipro TalentNext full stack lab exercises (Day 15 to Day 23). I built one single app and added new topics day by day.

## How to Run

```bash
cd Day-15-to-23-React/student-react-app
npm install
npm run dev
```

Then open the URL shown in the terminal (usually `http://localhost:5173`).

To make a production build:

```bash
npm run build
```

## Pages in This App

| Route | Page |
|---|---|
| `/` | Home — Welcome component + student records |
| `/students` | Student list with search |
| `/students/:id` | One student details (dynamic route) |
| `/courses` | Course list |
| `/practice` | Counter, marks calculator, events, refs, lifecycle, forms, HOC, render props |
| `/backend` | CRUD with backend API (`http://localhost:8080/students`) |
| `/login` | Login page |
| `/dashboard` | Protected dashboard (login required) |
| `/about` | About me and this project |

## Folder Structure

```text
src/
  components/   Reusable components (Header, Footer, StudentCard, forms, demos)
  pages/        One file for each route/page
  context/      AuthContext and AppContext (Context API)
  hoc/          withLogger Higher Order Component
  data/         Sample students and courses data
  App.jsx       All routes
  main.jsx      App entry point (BrowserRouter + providers)
  index.css     All styling
```

## Topics Covered

Components and JSX, props, state (`useState`), events, refs (`useRef`), lifecycle methods, `useEffect`, controlled and uncontrolled forms, validation, HOC, render props, Context API, React Router, nested and dynamic routing, protected routes, and backend integration with `fetch`.
