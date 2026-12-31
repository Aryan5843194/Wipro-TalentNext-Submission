package com.aryan.monolith.marks;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/marks")
public class MarksController {
    private final MarksService service;
    public MarksController(MarksService service) { this.service = service; }
    @GetMapping public List<Marks> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public Marks getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public ResponseEntity<Marks> create(@RequestBody Marks item) {
        return new ResponseEntity<>(service.create(item), HttpStatus.CREATED); }
    @DeleteMapping("/{id}") public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id); return ResponseEntity.ok("Marks deleted successfully"); }
}
