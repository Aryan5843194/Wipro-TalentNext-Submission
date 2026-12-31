// Day 28 - @Input and @Output in a reusable card component
import { Component, EventEmitter, Input, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Student } from '../../models/student.model';

@Component({
  selector: 'app-student-card',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './student-card.component.html',
  styleUrl: './student-card.component.css',
})
export class StudentCardComponent {
  @Input() student!: Student; // data comes from parent (student-list)
  @Output() selectStudent = new EventEmitter<Student>(); // event goes to parent
  @Output() deleteStudent = new EventEmitter<number>();

  onView(): void {
    this.selectStudent.emit(this.student);
  }

  onDelete(): void {
    this.deleteStudent.emit(this.student.id);
  }
}
