# Day 33 - Angular Material

Wipro TalentNext Full Stack practice
Student: Aryan Singh (2300030048)

## Topic

Material UI components in a dashboard page.

## Where is the code?

All Angular days use one app: [`Day-25-to-33-Angular/student-angular-app`](../Day-25-to-33-Angular/student-angular-app)

- `src/app/components/dashboard/dashboard.component.*` - `MatToolbar`, `MatSidenav`, `MatTable` with `MatPaginator` and `MatSort`, `MatFormField` + `MatInput` filter, `MatButton`, `MatDialog`
- `src/app/components/student-dialog/student-dialog.component.*` - dialog opened from dashboard
- `src/styles.css` and `angular.json` - Material indigo-pink theme
- `package.json` - `@angular/material` and `@angular/cdk`

## Try it

Open `/dashboard` after `ng serve`. Try sorting a column, changing page, typing in filter, and clicking View for the dialog.

Full `ng build` was not run for this practice folder. Run `npm install` and
`ng serve` inside `student-angular-app` to run the app.
