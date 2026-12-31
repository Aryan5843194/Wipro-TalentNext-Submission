# Day 27 - Directives and Pipes

Wipro TalentNext Full Stack practice
Student: Aryan Singh (2300030048)

## Topic

Built-in directives and pipes, plus one custom pipe.

## Where is the code?

All Angular days use one app: [`Day-25-to-33-Angular/student-angular-app`](../Day-25-to-33-Angular/student-angular-app)

- `src/app/components/student-list/student-list.component.*` - new `@for` and `@if` syntax, `ngClass`, `ngStyle`, pipes
- `src/app/components/student/student.component.*` - `@if` / `@else` and `@switch` for grade, `ngClass`, `ngStyle`
- `src/app/pipes/department-filter.pipe.ts` - custom pipe to filter students by department
- Pipes used: `uppercase`, `date`, `currency`, `decimal` (number pipe)

## Try it

Note: old syntax `*ngIf` and `*ngFor` does the same work as new `@if` and `@for`. New Angular projects use `@if` / `@for`. Both are explained in comments in the student-list template.

Full `ng build` was not run for this practice folder. Run `npm install` and
`ng serve` inside `student-angular-app` to run the app.
