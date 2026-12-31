package com.aryan.studentservice.controller;
import com.aryan.studentservice.entity.Student;
import com.aryan.studentservice.service.StudentService;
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
    @PutMapping("/{id}") public Student update(@PathVariable Long id, @RequestBody Student item) {
        return service.update(id, item); }
    @DeleteMapping("/{id}") public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id); return ResponseEntity.ok("Student deleted successfully"); }
}
