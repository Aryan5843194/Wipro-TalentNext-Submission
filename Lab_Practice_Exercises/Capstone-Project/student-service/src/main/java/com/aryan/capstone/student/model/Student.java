package com.aryan.capstone.student.model;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
@Table(name = "students")
public class Student {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String name;
    @Email @NotBlank @Column(unique = true, nullable = false)
    private String email;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY) // never sent back in JSON
    @Column(nullable = false) private String password; // stored as BCrypt hash only
    private String course;
    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private Role role = Role.STUDENT;
    public Student() {}
    public Student(String name, String email, String password, String course, Role role) {
        this.name = name; this.email = email; this.password = password; this.course = course; this.role = role;
    }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getEmail() { return email; } public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; } public void setPassword(String password) { this.password = password; }
    public String getCourse() { return course; } public void setCourse(String course) { this.course = course; }
    public Role getRole() { return role; } public void setRole(Role role) { this.role = role; }
}
