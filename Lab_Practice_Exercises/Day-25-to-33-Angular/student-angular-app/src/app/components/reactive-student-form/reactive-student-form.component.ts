// Day 32 - Reactive form (FormBuilder + Validators)
import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { StudentService } from '../../services/student.service';

@Component({
  selector: 'app-reactive-student-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './reactive-student-form.component.html',
  styleUrl: './reactive-student-form.component.css',
})
export class ReactiveStudentFormComponent {
  studentForm: FormGroup;
  departments = ['CSE', 'ECE', 'MECH', 'EEE'];

  constructor(
    private fb: FormBuilder,
    private studentService: StudentService,
    private router: Router
  ) {
    this.studentForm = this.fb.group({
      name: ['', [Validators.required, Validators.minLength(3)]],
      email: ['', [Validators.required, Validators.email]],
      department: ['CSE', Validators.required],
      marks: [0, [Validators.required, Validators.min(0), Validators.max(100)]],
      fee: [0, [Validators.required, Validators.min(0)]],
    });
  }

  // Shortcuts for template error messages
  get name() { return this.studentForm.get('name'); }
  get email() { return this.studentForm.get('email'); }
  get marks() { return this.studentForm.get('marks'); }

  onSubmit(): void {
    if (this.studentForm.invalid) {
      this.studentForm.markAllAsTouched();
      return;
    }
    const student = {
      id: 0,
      ...this.studentForm.value,
      joinedDate: new Date().toISOString().slice(0, 10),
    };
    this.studentService.addStudent(student).subscribe({
      next: (saved) => {
        console.log('Student added (reactive form):', saved);
        this.router.navigate(['/students']);
      },
      error: (err) => console.error('Error adding student', err),
    });
  }
}
