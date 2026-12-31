// Day 24 - Exercise 3: Class, properties, constructor and methods
// Aryan Singh (2300030048)

class Student {
  // Properties
  id: number;
  name: string;
  department: string;
  marks: number;

  // Constructor: runs when object is created
  constructor(id: number, name: string, department: string, marks: number) {
    this.id = id;
    this.name = name;
    this.department = department;
    this.marks = marks;
  }

  // Method
  displayDetails(): void {
    console.log("Id:", this.id);
    console.log("Name:", this.name);
    console.log("Department:", this.department);
    console.log("Marks:", this.marks);
  }

  getResult(): string {
    if (this.marks >= 40) {
      return "Pass";
    } else {
      return "Fail";
    }
  }
}

let student1 = new Student(2300030048, "Aryan Singh", "CSE", 86);
student1.displayDetails();
console.log("Result:", student1.getResult());

let student2 = new Student(2300030049, "Rahul Kumar", "ECE", 35);
student2.displayDetails();
console.log("Result:", student2.getResult());

export {};
