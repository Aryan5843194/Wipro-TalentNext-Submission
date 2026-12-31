// Day 24 - Exercise 6: Array of student objects
// Aryan Singh (2300030048)

interface Student {
  id: number;
  name: string;
  department: string;
  marks: number;
}

let students: Student[] = [
  { id: 2300030048, name: "Aryan Singh", department: "CSE", marks: 86 },
  { id: 2300030049, name: "Rahul Kumar", department: "ECE", marks: 72 },
  { id: 2300030050, name: "Sneha Reddy", department: "CSE", marks: 92 },
  { id: 2300030051, name: "Kiran Patel", department: "MECH", marks: 65 },
];

console.log("All Students:");
students.forEach((student) => {
  console.log(`${student.id} | ${student.name} | ${student.department} | ${student.marks}`);
});

// filter: only CSE students
let cseStudents = students.filter((student) => student.department === "CSE");
console.log("CSE Students:", cseStudents.length);

// map: only names
let names: string[] = students.map((student) => student.name);
console.log("Names:", names);

// find: search one student by id
let found = students.find((student) => student.id === 2300030048);
console.log("Found Student:", found);

// Add new student using push
students.push({ id: 2300030052, name: "Anjali Verma", department: "CSE", marks: 88 });
console.log("Total Students After Adding:", students.length);

// Average marks using reduce
let totalMarks = students.reduce((sum, student) => sum + student.marks, 0);
console.log("Average Marks:", totalMarks / students.length);

export {};
