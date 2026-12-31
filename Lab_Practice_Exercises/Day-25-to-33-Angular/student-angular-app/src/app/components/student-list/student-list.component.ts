// Day 27 directives/pipes + Day 28 nested card + Day 30 service + Day 31 routing
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { Student } from '../../models/student.model';
import { StudentService } from '../../services/student.service';
import { StudentCardComponent } from '../student-card/student-card.component';
import { DepartmentFilterPipe } from '../../pipes/department-filter.pipe';

@Component({
  selector: 'app-student-list',
  standalone: true,
  imports: [CommonModule, FormsModule, StudentCardComponent, DepartmentFilterPipe],
  templateUrl: './student-list.component.html',
  styleUrl: './student-list.component.css',
})
export class StudentListComponent implements OnInit {
  students: Student[] = [];
  selectedDepartment = 'ALL';
  departments = ['ALL', 'CSE', 'ECE', 'MECH'];
  isLoading = true;

  constructor(private studentService: StudentService, private router: Router) {}

  ngOnInit(): void {
    this.loadStudents();
  }

  loadStudents(): void {
    this.studentService.getStudents().subscribe({
      next: (data) => {
        this.students = data;
        this.isLoading = false;
      },
      error: (err) => {
        console.error('Error loading students', err);
        this.isLoading = false;
      },
    });
  }

  onSelectStudent(student: Student): void {
    this.router.navigate(['/students', student.id]);
  }

  onDeleteStudent(id: number): void {
    this.studentService.deleteStudent(id).subscribe(() => {
      this.students = this.students.filter((s) => s.id !== id);
    });
  }
}
