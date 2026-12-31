// Day 24 - Exercise 5: Interfaces
// Aryan Singh (2300030048)

// Interface defines the structure of an object
interface Student {
  id: number;
  name: string;
  department: string;
  marks: number;
  email?: string; // optional property
}

interface Course {
  courseName: string;
  duration: string;
  displayCourse(): void;
}

// Object following Student interface
let student1: Student = {
  id: 2300030048,
  name: "Aryan Singh",
  department: "CSE",
  marks: 86,
  email: "aryan@example.com",
};

let student2: Student = {
  id: 2300030049,
  name: "Rahul Kumar",
  department: "ECE",
  marks: 78,
  // email is optional, so it can be skipped
};

function printStudent(student: Student): void {
  console.log(`${student.id} - ${student.name} - ${student.department} - ${student.marks}`);
}

printStudent(student1);
printStudent(student2);

// Class implementing an interface
class FullStackCourse implements Course {
  courseName: string = "Java Full Stack";
  duration: string = "6 months";

  displayCourse(): void {
    console.log(`Course: ${this.courseName}, Duration: ${this.duration}`);
  }
}

let course = new FullStackCourse();
course.displayCourse();

export {};
