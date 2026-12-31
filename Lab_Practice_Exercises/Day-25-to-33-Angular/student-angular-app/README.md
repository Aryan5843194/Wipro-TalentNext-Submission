# Student Angular App (Day 25-33)

Wipro TalentNext Full Stack practice - Aryan Singh (2300030048)

Angular 18 standalone components app: data binding, directives, pipes,
nested components, lifecycle hooks, services, routing, HttpClient,
template-driven and reactive forms, Angular Material dashboard.

## Run

```bash
npm install
ng serve
# open http://localhost:4200
```

Routes: `/home`, `/students`, `/students/:id`, `/add-student`,
`/add-student-reactive`, `/parent`, `/dashboard`

Note: full `ng build` was not run for this practice folder. Run
`npm install` first. The student service calls `api/students` with
HttpClient and falls back to local sample data, so no backend is needed.
