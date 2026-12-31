package com.aryan.monolith.department;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    private final DepartmentService service;
    public DepartmentController(DepartmentService service) { this.service = service; }
    @GetMapping public List<Department> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public Department getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public ResponseEntity<Department> create(@RequestBody Department item) {
        return new ResponseEntity<>(service.create(item), HttpStatus.CREATED); }
    @DeleteMapping("/{id}") public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id); return ResponseEntity.ok("Department deleted successfully"); }
}
