package com.aryan.capstone.marks.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name = "marks")
public class Marks {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotNull private Long studentId;
    @NotNull private Long courseId;
    @NotBlank private String subject;
    @Min(0) private double marksObtained;
    @Min(1) private double totalMarks;
    private String grade;
    public Marks() {}
    public Marks(Long studentId, Long courseId, String subject, double marksObtained, double totalMarks) {
        this.studentId = studentId; this.courseId = courseId; this.subject = subject;
        this.marksObtained = marksObtained; this.totalMarks = totalMarks;
    }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Long getStudentId() { return studentId; } public void setStudentId(Long s) { this.studentId = s; }
    public Long getCourseId() { return courseId; } public void setCourseId(Long c) { this.courseId = c; }
    public String getSubject() { return subject; } public void setSubject(String subject) { this.subject = subject; }
    public double getMarksObtained() { return marksObtained; } public void setMarksObtained(double m) { this.marksObtained = m; }
    public double getTotalMarks() { return totalMarks; } public void setTotalMarks(double t) { this.totalMarks = t; }
    public String getGrade() { return grade; } public void setGrade(String grade) { this.grade = grade; }
}
