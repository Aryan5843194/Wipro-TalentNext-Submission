package com.aryan.studentservice.controller;
import com.aryan.studentservice.client.CourseClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/students")
public class StudentCourseController {
    private final CourseClient courseClient;
    public StudentCourseController(CourseClient courseClient) { this.courseClient = courseClient; }
    // Student service calls course service through Feign (service discovery + load balancing)
    @GetMapping("/courses")
    public List<Map<String, Object>> coursesForStudents() { return courseClient.getAllCourses(); }
}
