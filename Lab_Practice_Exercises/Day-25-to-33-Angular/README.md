# Day 25 to 33 - Angular

Wipro TalentNext Full Stack practice
Student: Aryan Singh (2300030048)

One Angular app covers Day 25 to Day 33: `student-angular-app/`

| Day | Topic | Main files in the app |
| --- | --- | --- |
| 25 | Angular CLI, setup | `package.json`, `angular.json`, `src/main.ts`, `src/app/app.component.*` |
| 26 | Data binding | `components/home/`, `components/student/` |
| 27 | Directives and pipes | `components/student-list/`, `pipes/department-filter.pipe.ts` |
| 28 | Nested components | `components/parent/`, `components/child/`, `components/student-card/` |
| 29 | Lifecycle hooks | `components/child/child.component.ts`, `components/student-details/` |
| 30 | Services and DI | `services/student.service.ts` |
| 31 | Routing and HttpClient | `app.routes.ts`, `services/student.service.ts` |
| 32 | Forms | `components/add-student/`, `components/reactive-student-form/` |
| 33 | Angular Material | `components/dashboard/`, `components/student-dialog/` |

Each day also has its own README folder (`Day-25-Angular-CLI` to
`Day-33-Angular-Material`) explaining that day.

## How to run

```bash
cd student-angular-app
npm install
ng serve
# open http://localhost:4200
```

Routes: `/home`, `/students`, `/students/:id`, `/add-student`,
`/add-student-reactive`, `/parent`, `/dashboard`

Note: full `ng build` was not run here. The source is complete in standard
Angular structure; run `npm install` first, then `ng serve` or `ng build`.
The student service calls `api/students` with HttpClient and falls back to
local sample data, so the app works without a backend.
