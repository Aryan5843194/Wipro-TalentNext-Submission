// Day 30 - Service and Dependency Injection
// Day 31 - HttpClient with local fallback data
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, of } from 'rxjs';
import { catchError, map } from 'rxjs/operators';
import { Student } from '../models/student.model';

@Injectable({
  providedIn: 'root', // one shared instance for the whole app
})
export class StudentService {
  // Backend API url. Change this when Spring Boot / Node API is ready.
  private apiUrl = 'api/students';

  // Local sample data, used when the API is not running
  private localStudents: Student[] = [
    { id: 1, name: 'Aryan Singh', email: 'aryan@example.com', department: 'CSE', marks: 86, fee: 120000, joinedDate: '2023-08-01' },
    { id: 2, name: 'Rahul Kumar', email: 'rahul@example.com', department: 'ECE', marks: 72, fee: 110000, joinedDate: '2023-08-02' },
    { id: 3, name: 'Sneha Reddy', email: 'sneha@example.com', department: 'CSE', marks: 92, fee: 120000, joinedDate: '2023-08-03' },
    { id: 4, name: 'Kiran Patel', email: 'kiran@example.com', department: 'MECH', marks: 65, fee: 100000, joinedDate: '2023-08-04' },
    { id: 5, name: 'Anjali Verma', email: 'anjali@example.com', department: 'CSE', marks: 88, fee: 120000, joinedDate: '2023-08-05' },
  ];

  constructor(private http: HttpClient) {}

  getStudents(): Observable<Student[]> {
    return this.http.get<Student[]>(this.apiUrl).pipe(
      catchError(() => of([...this.localStudents])) // fallback: local data
    );
  }

  getStudentById(id: number): Observable<Student | undefined> {
    return this.http.get<Student>(`${this.apiUrl}/${id}`).pipe(
      catchError(() => of(this.localStudents.find((s) => s.id === id)))
    );
  }

  addStudent(student: Student): Observable<Student> {
    return this.http.post<Student>(this.apiUrl, student).pipe(
      catchError(() => {
        const newStudent = { ...student, id: this.nextId() };
        this.localStudents.push(newStudent);
        return of(newStudent);
      })
    );
  }

  updateStudent(student: Student): Observable<Student> {
    return this.http.put<Student>(`${this.apiUrl}/${student.id}`, student).pipe(
      catchError(() => {
        const index = this.localStudents.findIndex((s) => s.id === student.id);
        if (index >= 0) {
          this.localStudents[index] = { ...student };
        }
        return of(student);
      })
    );
  }

  deleteStudent(id: number): Observable<boolean> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`).pipe(
      map(() => true),
      catchError(() => {
        this.localStudents = this.localStudents.filter((s) => s.id !== id);
        return of(true);
      })
    );
  }

  private nextId(): number {
    return this.localStudents.length > 0
      ? Math.max(...this.localStudents.map((s) => s.id)) + 1
      : 1;
  }
}
