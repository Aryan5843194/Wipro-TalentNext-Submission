# Day 28 - Nested Components, @Input and @Output

Wipro TalentNext Full Stack practice
Student: Aryan Singh (2300030048)

## Topic

Parent-child communication between components.

## Where is the code?

All Angular days use one app: [`Day-25-to-33-Angular/student-angular-app`](../Day-25-to-33-Angular/student-angular-app)

- `src/app/components/parent/parent.component.*` - parent sends data and receives event
- `src/app/components/child/child.component.*` - `@Input()` receives data, `@Output()` sends event to parent
- `src/app/components/student-card/student-card.component.*` - `@Input() student`, `@Output() selectStudent / deleteStudent`
- `src/app/components/student-list/` - uses student-card for every student

## Try it

Parent passes a message to child. Child button click sends a message back to parent.

Full `ng build` was not run for this practice folder. Run `npm install` and
`ng serve` inside `student-angular-app` to run the app.
