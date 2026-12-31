package com.aryan.studentservice.controller;
import com.aryan.studentservice.client.CourseClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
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

    @GetMapping("/courses")
    @CircuitBreaker(name = "courseService", fallbackMethod = "coursesFallback")
    public List<Map<String, Object>> coursesForStudents() { return courseClient.getAllCourses(); }

    // Fallback runs when course-service is down or the circuit is OPEN.
    // Same return type, plus Throwable as the last parameter.
    public List<Map<String, Object>> coursesFallback(Throwable ex) {
        return List.of(Map.of("message", "Course service is down, please try after some time"));
    }
}
