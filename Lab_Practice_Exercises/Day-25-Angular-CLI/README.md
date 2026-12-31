# Day 25 - Angular CLI and Project Setup

Wipro TalentNext Full Stack practice
Student: Aryan Singh (2300030048)

## Topic

Creating an Angular project with Angular CLI, project structure, components.

## Where is the code?

All Angular days use one app: [`Day-25-to-33-Angular/student-angular-app`](../Day-25-to-33-Angular/student-angular-app)

- `package.json` - Angular 18 dependencies and scripts (`ng serve`, `ng build`)
- `angular.json` - basic workspace / build configuration
- `tsconfig.json` and `tsconfig.app.json` - TypeScript settings for Angular
- `src/main.ts` - starting point, bootstraps the root component
- `src/index.html` - main HTML page with `<app-root>`
- `src/styles.css` - global styles
- `src/app/app.component.*` - root component
- `src/app/app.config.ts` - router, HttpClient and animations providers
- `src/app/components/header/` and `footer/` - first components

## Try it

```bash
npm install -g @angular/cli
ng new student-angular-app
cd student-angular-app
ng serve
# open http://localhost:4200
ng generate component components/home
```

Full `ng build` was not run for this practice folder. Run `npm install` and
`ng serve` inside `student-angular-app` to run the app.
