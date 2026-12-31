# Day 30 - Services and Dependency Injection

Wipro TalentNext Full Stack practice
Student: Aryan Singh (2300030048)

## Topic

Creating a service and injecting it into components.

## Where is the code?

All Angular days use one app: [`Day-25-to-33-Angular/student-angular-app`](../Day-25-to-33-Angular/student-angular-app)

- `src/app/services/student.service.ts` - `StudentService` with `@Injectable({ providedIn: 'root' })`, methods `getStudents`, `getStudentById`, `addStudent`, `updateStudent`, `deleteStudent`
- `src/app/models/student.model.ts` - Student interface
- Service is injected in student-list, student-details, add-student, reactive form and dashboard components

## Try it

One service keeps student data and logic. Components only call service methods.

Full `ng build` was not run for this practice folder. Run `npm install` and
`ng serve` inside `student-angular-app` to run the app.
