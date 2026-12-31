package com.aryan.capstone.marks.controller;
import com.aryan.capstone.marks.client.StudentClient;
import com.aryan.capstone.marks.model.Marks;
import com.aryan.capstone.marks.service.MarksService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/marks")
public class MarksController {
    private final MarksService service;
    private final StudentClient studentClient;
    public MarksController(MarksService service, StudentClient studentClient) {
        this.service = service; this.studentClient = studentClient;
    }
    @GetMapping public List<Marks> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public Marks getById(@PathVariable Long id) { return service.getById(id); }
    @GetMapping("/student/{studentId}")
    public List<Marks> getByStudent(@PathVariable Long studentId) { return service.getByStudentId(studentId); }
    // Demo endpoint for circuit breaker: combines student info + marks.
    // Stop student-service and call again to see the fallback message.
    @GetMapping("/student/{studentId}/summary")
    public Map<String, Object> summary(@PathVariable Long studentId,
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        Map<String, Object> result = new HashMap<>();
        result.put("student", studentClient.getStudent(studentId, authHeader));
        result.put("marks", service.getByStudentId(studentId));
        return result;
    }
    @PostMapping public ResponseEntity<Marks> create(@Valid @RequestBody Marks marks) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(marks));
    }
    @PutMapping("/{id}") public Marks update(@PathVariable Long id, @Valid @RequestBody Marks marks) {
        return service.update(id, marks);
    }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id); return ResponseEntity.noContent().build();
    }
}
