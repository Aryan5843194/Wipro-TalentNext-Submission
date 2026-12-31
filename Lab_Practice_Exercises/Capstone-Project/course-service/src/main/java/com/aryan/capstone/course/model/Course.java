package com.aryan.capstone.course.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name = "courses")
public class Course {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank private String title;
    @NotBlank @Column(unique = true, nullable = false) private String code;
    @Min(1) private int credits;
    private String facultyName;
    public Course() {}
    public Course(String title, String code, int credits, String facultyName) {
        this.title = title; this.code = code; this.credits = credits; this.facultyName = facultyName;
    }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; } public void setTitle(String title) { this.title = title; }
    public String getCode() { return code; } public void setCode(String code) { this.code = code; }
    public int getCredits() { return credits; } public void setCredits(int credits) { this.credits = credits; }
    public String getFacultyName() { return facultyName; } public void setFacultyName(String f) { this.facultyName = f; }
}
