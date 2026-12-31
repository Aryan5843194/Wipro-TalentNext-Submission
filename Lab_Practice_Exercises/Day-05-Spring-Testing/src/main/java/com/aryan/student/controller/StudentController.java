package com.aryan.student.controller;
import com.aryan.student.entity.Student;
import com.aryan.student.service.StudentService;
import com.aryan.student.dto.StudentRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) { this.service = service; }

    @GetMapping
    public Page<Student> getAll(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "5") int size,
                                @RequestParam(defaultValue = "studentId") String sortBy) {
        return service.getAllStudents(PageRequest.of(page, size, Sort.by(sortBy).ascending()));
    }
    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id) { return service.getStudentById(id); }
    @PostMapping
    public ResponseEntity<Student> create(@Valid @RequestBody StudentRequest request) {
        return new ResponseEntity<>(service.createStudent(request), HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @Valid @RequestBody StudentRequest request) {
        return service.updateStudent(id, request);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteStudent(id);
        return ResponseEntity.ok("Student deleted successfully");
    }
    @GetMapping("/department/{department}")
    public List<Student> byDepartment(@PathVariable String department) { return service.getByDepartment(department); }
    @GetMapping("/search")
    public List<Student> search(@RequestParam String name) { return service.searchByName(name); }
    @GetMapping("/marks/{marks}")
    public List<Student> byMarks(@PathVariable int marks) { return service.getByMarksGreaterThan(marks); }
    @GetMapping("/top")
    public List<Student> top(@RequestParam String department, @RequestParam(defaultValue = "60") int minMarks) {
        return service.getTopStudents(department, minMarks);
    }
}
