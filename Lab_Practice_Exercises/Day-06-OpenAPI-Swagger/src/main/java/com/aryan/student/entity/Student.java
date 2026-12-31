package com.aryan.student.entity;
import jakarta.persistence.*;
import java.util.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "students")
public class Student {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;
    private String studentName;
    private String department;
    @Column(unique = true)
    private String email;
    private int marks;

    // OneToOne: one student has one address
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    private Address address;

    // ManyToOne side of Department OneToMany Students
    @ManyToOne
    @JoinColumn(name = "department_id")
    @JsonIgnore
    private Department departmentInfo;

    // ManyToMany: many students join many courses
    @ManyToMany
    @JoinTable(name = "student_course",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id"))
    private List<Course> courses = new ArrayList<>();

    public Student() { }
    public Student(String studentName, String department, String email, int marks) {
        this.studentName = studentName; this.department = department;
        this.email = email; this.marks = marks;
    }
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getMarks() { return marks; }
    public void setMarks(int marks) { this.marks = marks; }
    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
    public Department getDepartmentInfo() { return departmentInfo; }
    public void setDepartmentInfo(Department departmentInfo) { this.departmentInfo = departmentInfo; }
    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
}
