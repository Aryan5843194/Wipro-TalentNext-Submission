# Day 31 - Routing and HttpClient

Wipro TalentNext Full Stack practice
Student: Aryan Singh (2300030048)

## Topic

Routes with parameters and HTTP calls with local fallback data.

## Where is the code?

All Angular days use one app: [`Day-25-to-33-Angular/student-angular-app`](../Day-25-to-33-Angular/student-angular-app)

- `src/app/app.routes.ts` - routes: `/home`, `/students`, `/students/:id`, `/add-student`, `/dashboard` (plus `/add-student-reactive` and `/parent`)
- `src/app/components/header/header.component.*` - `routerLink` navigation menu
- `src/app/services/student.service.ts` - `HttpClient` GET / POST / PUT / DELETE to `api/students`; if API is not running, `catchError` returns local sample data so the app still works
- `src/app/app.config.ts` - `provideRouter(routes)` and `provideHttpClient()`

## Try it

Because no backend is needed for practice, the app shows local data when the API call fails. Connect a Spring Boot / Node API at `api/students` later and the same code will use real data.

Full `ng build` was not run for this practice folder. Run `npm install` and
`ng serve` inside `student-angular-app` to run the app.
