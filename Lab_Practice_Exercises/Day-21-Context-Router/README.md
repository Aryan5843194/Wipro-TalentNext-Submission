# Day 21 — Context API and React Router

**Name:** Aryan Singh  
**Roll Number:** 2300030048

## What I Learned

- **Context API** shares data with all components without passing props at every level ("prop drilling" problem).
- **AuthContext** stores the logged-in user. Any component can use `useAuth()`.
- **React Router** (`react-router-dom`) creates multiple pages in one app: `BrowserRouter`, `Routes`, `Route`, `NavLink`, `useNavigate`.
- A **protected route** opens only after login. Otherwise it redirects to the login page.

## Exercises and Files

| Exercise | File in the app |
|---|---|
| Context API (students, courses, theme) | `src/context/AppContext.jsx` |
| AuthContext with login/logout | `src/context/AuthContext.jsx` |
| Router setup and all routes | `src/main.jsx`, `src/App.jsx` |
| Home / Students / Courses / About pages | `src/pages/HomePage.jsx`, `StudentsPage.jsx`, `CoursesPage.jsx`, `AboutPage.jsx` |
| Login page | `src/pages/LoginPage.jsx` |
| Protected dashboard route | `src/components/ProtectedRoute.jsx`, `src/pages/DashboardPage.jsx` |

All files are inside `Day-15-to-23-React/student-react-app/`.

## How to Run

```bash
cd ../Day-15-to-23-React/student-react-app
npm install
npm run dev
```

Open `http://localhost:5173` and use the top navigation. Try opening `/dashboard` before login — it will redirect to `/login`. Login with any name to see the dashboard. The theme button on the home page uses Context API.

## Expected Output

Navigation works without page reload. After login, the header shows Dashboard and Logout, and the dashboard shows total students, total courses and average marks.
