// Day 33 - Angular Material dialog
import { Component, Inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MAT_DIALOG_DATA, MatDialogModule, MatDialogRef } from '@angular/material/dialog';
import { MatButtonModule } from '@angular/material/button';
import { Student } from '../../models/student.model';

@Component({
  selector: 'app-student-dialog',
  standalone: true,
  imports: [CommonModule, MatDialogModule, MatButtonModule],
  templateUrl: './student-dialog.component.html',
  styleUrl: './student-dialog.component.css',
})
export class StudentDialogComponent {
  constructor(
    public dialogRef: MatDialogRef<StudentDialogComponent>,
    @Inject(MAT_DIALOG_DATA) public student: Student
  ) {}

  close(): void {
    this.dialogRef.close();
  }
}
