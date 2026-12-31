// Day 24 - Exercise 2: Arrays, functions, loops and conditions
// Aryan Singh (2300030048)

let subjects: string[] = ["Java", "TypeScript", "Angular", "Spring Boot"];
let marksList: number[] = [80, 90, 75, 85];

console.log("Subjects using for loop:");
for (let i = 0; i < subjects.length; i++) {
  console.log(i + 1 + ". " + subjects[i]);
}

console.log("Marks using for-of loop:");
for (let mark of marksList) {
  console.log(mark);
}

// Function with parameter types and return type
function calculateTotal(marks: number[]): number {
  let total = 0;
  for (let mark of marks) {
    total = total + mark;
  }
  return total;
}

function getGrade(average: number): string {
  if (average >= 90) {
    return "A";
  } else if (average >= 75) {
    return "B";
  } else if (average >= 60) {
    return "C";
  } else {
    return "Need Improvement";
  }
}

// Arrow function
const greet = (name: string): string => {
  return "Hello, " + name;
};

let total: number = calculateTotal(marksList);
let average: number = total / marksList.length;

console.log(greet("Aryan"));
console.log("Total Marks:", total);
console.log("Average Marks:", average);
console.log("Grade:", getGrade(average));

// while loop example
let count = 1;
while (count <= 3) {
  console.log("Practice Day:", count);
  count++;
}

export {};
