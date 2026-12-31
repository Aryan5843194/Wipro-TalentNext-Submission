// Day 26 binding + Day 27 directives (@if/@switch, ngClass, ngStyle) and pipes
import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Student } from '../../models/student.model';

@Component({
  selector: 'app-student',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './student.component.html',
  styleUrl: './student.component.css',
})
export class StudentComponent {
  @Input() student: Student = {
    id: 1,
    name: 'Aryan Singh',
    email: 'aryan@example.com',
    department: 'CSE',
    marks: 86,
    fee: 120000,
    joinedDate: '2023-08-01',
  };

  get grade(): string {
    if (this.student.marks >= 90) return 'A';
    if (this.student.marks >= 75) return 'B';
    if (this.student.marks >= 60) return 'C';
    return 'D';
  }
}
