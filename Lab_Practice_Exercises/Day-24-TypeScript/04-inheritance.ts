// Day 24 - Exercise 4: Inheritance
// Aryan Singh (2300030048)

// Parent class
class Person {
  name: string;
  age: number;

  constructor(name: string, age: number) {
    this.name = name;
    this.age = age;
  }

  introduce(): void {
    console.log(`I am ${this.name} and I am ${this.age} years old.`);
  }
}

// Child class extends parent class
class Student extends Person {
  rollNumber: number;
  department: string;

  constructor(name: string, age: number, rollNumber: number, department: string) {
    super(name, age); // calls parent constructor
    this.rollNumber = rollNumber;
    this.department = department;
  }

  // Method overriding: same method name as parent
  introduce(): void {
    console.log(
      `I am ${this.name}, roll number ${this.rollNumber}, from ${this.department} department.`
    );
  }

  study(): void {
    console.log(this.name + " is studying TypeScript.");
  }
}

class Teacher extends Person {
  subject: string;

  constructor(name: string, age: number, subject: string) {
    super(name, age);
    this.subject = subject;
  }

  teach(): void {
    console.log(this.name + " teaches " + this.subject + ".");
  }
}

let student = new Student("Aryan Singh", 21, 2300030048, "CSE");
student.introduce();
student.study();

let teacher = new Teacher("Priya Sharma", 35, "Angular");
teacher.introduce();
teacher.teach();

export {};
