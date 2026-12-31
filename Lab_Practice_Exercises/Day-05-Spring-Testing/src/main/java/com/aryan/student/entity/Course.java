package com.aryan.student.entity;
import jakarta.persistence.*; import java.util.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity @Table(name = "courses")
public class Course {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long courseId;
    private String courseName; private String courseCode;
    @ManyToMany(mappedBy = "courses") @JsonIgnore private List<Student> students = new ArrayList<>();
    public Course() { }
    public Long getCourseId() { return courseId; } public void setCourseId(Long id) { this.courseId = id; }
    public String getCourseName() { return courseName; } public void setCourseName(String n) { this.courseName = n; }
    public String getCourseCode() { return courseCode; } public void setCourseCode(String c) { this.courseCode = c; }
    public List<Student> getStudents() { return students; } public void setStudents(List<Student> s) { this.students = s; }
}
