// Day 24 - Exercise 1: Variables and data types in TypeScript
// Aryan Singh (2300030048)

let studentName: string = "Aryan Singh";
let rollNumber: number = 2300030048;
let marks: number = 86.5;
let isPresent: boolean = true;
let department: string = "CSE";

// const value cannot be changed later
const collegeName: string = "KL University";

// any type: can hold any value (use only when type is not known)
let extraInfo: any = "Wipro TalentNext";
extraInfo = 24; // allowed because type is any

// union type: value can be string or number
let studentId: string | number = "2300030048";
studentId = 2300030048;

console.log("Name:", studentName);
console.log("Roll Number:", rollNumber);
console.log("Marks:", marks);
console.log("Present:", isPresent);
console.log("Department:", department);
console.log("College:", collegeName);
console.log("Extra Info:", extraInfo);
console.log("Student Id:", studentId);

// Template string
console.log(`${studentName} is studying in ${department} department.`);

export {};
