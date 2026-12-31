package com.aryan.capstone.course.controller;
import com.aryan.capstone.course.model.Course;
import com.aryan.capstone.course.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/courses")
public class CourseController {
    private final CourseService service;
    public CourseController(CourseService service) { this.service = service; }
    @GetMapping public List<Course> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public Course getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public ResponseEntity<Course> create(@Valid @RequestBody Course course) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(course));
    }
    @PutMapping("/{id}") public Course update(@PathVariable Long id, @Valid @RequestBody Course course) {
        return service.update(id, course);
    }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id); return ResponseEntity.noContent().build();
    }
}
