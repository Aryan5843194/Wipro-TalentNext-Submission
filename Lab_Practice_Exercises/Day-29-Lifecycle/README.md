# Day 29 - Component Lifecycle Hooks

Wipro TalentNext Full Stack practice
Student: Aryan Singh (2300030048)

## Topic

Lifecycle hooks with console.log so the order is visible in browser console.

## Where is the code?

All Angular days use one app: [`Day-25-to-33-Angular/student-angular-app`](../Day-25-to-33-Angular/student-angular-app)

- `src/app/components/child/child.component.ts` - `ngOnChanges`, `ngOnInit`, `ngDoCheck`, `ngAfterViewInit`, `ngOnDestroy`
- `src/app/components/student-details/student-details.component.ts` - `ngOnInit` (read route id, load student) and `ngOnDestroy`

## Try it

Open browser console (F12) and visit `/students/1`. Then go to another page to see `ngOnDestroy`.

Full `ng build` was not run for this practice folder. Run `npm install` and
`ng serve` inside `student-angular-app` to run the app.
