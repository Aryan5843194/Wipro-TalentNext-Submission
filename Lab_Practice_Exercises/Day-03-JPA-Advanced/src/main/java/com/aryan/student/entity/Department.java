package com.aryan.student.entity;
import jakarta.persistence.*; import java.util.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity @Table(name = "departments")
public class Department {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long departmentId;
    private String departmentName;
    @OneToMany(mappedBy = "departmentInfo", cascade = CascadeType.ALL)
    @JsonIgnore private List<Student> students = new ArrayList<>();
    public Department() { }
    public Long getDepartmentId() { return departmentId; } public void setDepartmentId(Long id) { this.departmentId = id; }
    public String getDepartmentName() { return departmentName; } public void setDepartmentName(String n) { this.departmentName = n; }
    public List<Student> getStudents() { return students; } public void setStudents(List<Student> s) { this.students = s; }
}
