package com.aryan.student.controller;
import com.aryan.student.entity.Student;
import com.aryan.student.service.StudentService;
import com.aryan.student.dto.StudentRequest;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/students")
@Tag(name = "Student API", description = "CRUD and search operations for students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) { this.service = service; }

    @Operation(summary = "Get all students with pagination and sorting")
    @GetMapping
    public Page<Student> getAll(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "5") int size,
                                @RequestParam(defaultValue = "studentId") String sortBy) {
        return service.getAllStudents(PageRequest.of(page, size, Sort.by(sortBy).ascending()));
    }
    @Operation(summary = "Get student by id")
    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id) { return service.getStudentById(id); }
    @Operation(summary = "Create a new student")
    @PostMapping
    public ResponseEntity<Student> create(@Valid @RequestBody StudentRequest request) {
        return new ResponseEntity<>(service.createStudent(request), HttpStatus.CREATED);
    }
    @Operation(summary = "Update a student")
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @Valid @RequestBody StudentRequest request) {
        return service.updateStudent(id, request);
    }
    @Operation(summary = "Delete a student")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteStudent(id);
        return ResponseEntity.ok("Student deleted successfully");
    }
    @Operation(summary = "Get students by department")
    @GetMapping("/department/{department}")
    public List<Student> byDepartment(@PathVariable String department) { return service.getByDepartment(department); }
    @Operation(summary = "Search students by name")
    @GetMapping("/search")
    public List<Student> search(@RequestParam String name) { return service.searchByName(name); }
    @Operation(summary = "Get students with marks greater than given value")
    @GetMapping("/marks/{marks}")
    public List<Student> byMarks(@PathVariable int marks) { return service.getByMarksGreaterThan(marks); }
    @Operation(summary = "Top students of a department (custom JPQL)")
    @GetMapping("/top")
    public List<Student> top(@RequestParam String department, @RequestParam(defaultValue = "60") int minMarks) {
        return service.getTopStudents(department, minMarks);
    }
}
