# Day 32 - Forms (Template-Driven and Reactive)

Wipro TalentNext Full Stack practice
Student: Aryan Singh (2300030048)

## Topic

Both form types with validation.

## Where is the code?

All Angular days use one app: [`Day-25-to-33-Angular/student-angular-app`](../Day-25-to-33-Angular/student-angular-app)

- `src/app/components/add-student/add-student.component.*` - template-driven form: `ngForm`, `ngModel`, `required`, `email`, error messages
- `src/app/components/reactive-student-form/reactive-student-form.component.*` - reactive form: `FormBuilder`, `FormGroup`, `Validators.required / email / min / max`

## Try it

Open `/add-student` for template-driven form and `/add-student-reactive` for reactive form. Submit is disabled until the form is valid.

Full `ng build` was not run for this practice folder. Run `npm install` and
`ng serve` inside `student-angular-app` to run the app.
