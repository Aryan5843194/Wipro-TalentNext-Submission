// Day 27 - Custom pipe: filter students by department
import { Pipe, PipeTransform } from '@angular/core';
import { Student } from '../models/student.model';

@Pipe({
  name: 'departmentFilter',
  standalone: true,
})
export class DepartmentFilterPipe implements PipeTransform {
  transform(students: Student[], department: string): Student[] {
    if (!students || !department || department === 'ALL') {
      return students;
    }
    return students.filter(
      (student) => student.department.toLowerCase() === department.toLowerCase()
    );
  }
}
