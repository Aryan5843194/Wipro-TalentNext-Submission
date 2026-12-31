// Day 31 - Routing
import { Routes } from '@angular/router';
import { HomeComponent } from './components/home/home.component';
import { StudentListComponent } from './components/student-list/student-list.component';
import { StudentDetailsComponent } from './components/student-details/student-details.component';
import { AddStudentComponent } from './components/add-student/add-student.component';
import { ReactiveStudentFormComponent } from './components/reactive-student-form/reactive-student-form.component';
import { ParentComponent } from './components/parent/parent.component';
import { DashboardComponent } from './components/dashboard/dashboard.component';

export const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'home', component: HomeComponent },
  { path: 'students', component: StudentListComponent },
  { path: 'students/:id', component: StudentDetailsComponent },
  { path: 'add-student', component: AddStudentComponent },
  { path: 'add-student-reactive', component: ReactiveStudentFormComponent },
  { path: 'parent', component: ParentComponent },
  { path: 'dashboard', component: DashboardComponent },
  { path: '**', redirectTo: 'home' },
];
