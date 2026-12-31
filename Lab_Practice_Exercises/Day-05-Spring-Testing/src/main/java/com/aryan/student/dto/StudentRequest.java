package com.aryan.student.dto;
import jakarta.validation.constraints.*;
public class StudentRequest {
    @NotBlank(message = "Student name is required")
    @Size(min = 3, max = 50, message = "Name must be 3 to 50 characters")
    private String studentName;
    @NotBlank(message = "Department is required")
    private String department;
    @NotBlank(message = "Email is required")
    @Email(message = "Email format is not valid")
    private String email;
    @Min(value = 0, message = "Marks cannot be less than 0")
    @Max(value = 100, message = "Marks cannot be more than 100")
    private int marks;
    public String getStudentName() { return studentName; } public void setStudentName(String n) { this.studentName = n; }
    public String getDepartment() { return department; } public void setDepartment(String d) { this.department = d; }
    public String getEmail() { return email; } public void setEmail(String e) { this.email = e; }
    public int getMarks() { return marks; } public void setMarks(int m) { this.marks = m; }
}
