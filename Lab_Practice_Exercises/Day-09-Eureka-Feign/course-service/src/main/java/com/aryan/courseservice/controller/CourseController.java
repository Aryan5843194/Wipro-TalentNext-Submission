package com.aryan.courseservice.controller;
import com.aryan.courseservice.entity.Course;
import com.aryan.courseservice.service.CourseService;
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
    @PutMapping("/{id}") public Course update(@PathVariable Long id, @RequestBody Course item) {
        return service.update(id, item); }
    @DeleteMapping("/{id}") public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id); return ResponseEntity.ok("Course deleted successfully"); }
}
