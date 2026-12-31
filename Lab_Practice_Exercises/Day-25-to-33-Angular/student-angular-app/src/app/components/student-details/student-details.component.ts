// Day 29 lifecycle + Day 31 route parameter (:id)
import { Component, OnDestroy, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { Student } from '../../models/student.model';
import { StudentService } from '../../services/student.service';
import { StudentComponent } from '../student/student.component';

@Component({
  selector: 'app-student-details',
  standalone: true,
  imports: [CommonModule, RouterLink, StudentComponent],
  templateUrl: './student-details.component.html',
  styleUrl: './student-details.component.css',
})
export class StudentDetailsComponent implements OnInit, OnDestroy {
  student: Student | undefined;

  constructor(private route: ActivatedRoute, private studentService: StudentService) {
    console.log('StudentDetails: constructor called');
  }

  ngOnInit(): void {
    console.log('StudentDetails: ngOnInit called');
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.studentService.getStudentById(id).subscribe((data) => {
      this.student = data;
    });
  }

  ngOnDestroy(): void {
    console.log('StudentDetails: ngOnDestroy called');
  }
}
