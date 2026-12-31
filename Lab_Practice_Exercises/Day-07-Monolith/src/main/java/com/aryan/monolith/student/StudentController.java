package com.aryan.monolith.student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) { this.service = service; }
    @GetMapping public List<Student> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public Student getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public ResponseEntity<Student> create(@RequestBody Student item) {
        return new ResponseEntity<>(service.create(item), HttpStatus.CREATED); }
    @DeleteMapping("/{id}") public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id); return ResponseEntity.ok("Student deleted successfully"); }
}
