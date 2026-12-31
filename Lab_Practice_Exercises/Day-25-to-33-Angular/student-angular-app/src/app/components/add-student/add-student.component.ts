// Day 32 - Template-driven form (ngForm + ngModel)
import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { Router } from '@angular/router';
import { Student } from '../../models/student.model';
import { StudentService } from '../../services/student.service';

@Component({
  selector: 'app-add-student',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './add-student.component.html',
  styleUrl: './add-student.component.css',
})
export class AddStudentComponent {
  student: Student = {
    id: 0,
    name: '',
    email: '',
    department: 'CSE',
    marks: 0,
    fee: 0,
    joinedDate: new Date().toISOString().slice(0, 10),
  };
  departments = ['CSE', 'ECE', 'MECH', 'EEE'];
  submitted = false;

  constructor(private studentService: StudentService, private router: Router) {}

  onSubmit(form: NgForm): void {
    if (form.invalid) {
      return;
    }
    this.studentService.addStudent(this.student).subscribe({
      next: (saved) => {
        console.log('Student added:', saved);
        this.submitted = true;
        this.router.navigate(['/students']);
      },
      error: (err) => console.error('Error adding student', err),
    });
  }
}
