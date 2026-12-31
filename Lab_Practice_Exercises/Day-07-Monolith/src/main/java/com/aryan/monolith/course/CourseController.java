package com.aryan.monolith.course;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService service;
    public CourseController(CourseService service) { this.service = service; }
    @GetMapping public List<Course> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public Course getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public ResponseEntity<Course> create(@RequestBody Course item) {
        return new ResponseEntity<>(service.create(item), HttpStatus.CREATED); }
    @DeleteMapping("/{id}") public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id); return ResponseEntity.ok("Course deleted successfully"); }
}
