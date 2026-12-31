# Day 26 - Data Binding

Wipro TalentNext Full Stack practice
Student: Aryan Singh (2300030048)

## Topic

Interpolation, property binding, event binding and two-way binding with ngModel.

## Where is the code?

All Angular days use one app: [`Day-25-to-33-Angular/student-angular-app`](../Day-25-to-33-Angular/student-angular-app)

- `src/app/components/home/home.component.*` - all four binding types in one page: `{{ title }}` interpolation, `[disabled]` property binding, `(click)` event binding, `[(ngModel)]` two-way binding
- `src/app/components/student/student.component.*` - interpolation and property binding for one student
- `src/app/components/add-student/add-student.component.*` - ngModel in a form

## Try it

Open `/home` after `ng serve`. Type your name in the input and click the counter button to see binding working.

Full `ng build` was not run for this practice folder. Run `npm install` and
`ng serve` inside `student-angular-app` to run the app.
