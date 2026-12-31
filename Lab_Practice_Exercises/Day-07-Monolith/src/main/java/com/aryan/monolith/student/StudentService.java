package com.aryan.monolith.student;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class StudentService {
    private final StudentRepository repository;
    public StudentService(StudentRepository repository) { this.repository = repository; }
    public List<Student> getAll() { return repository.findAll(); }
    public Student getById(Long id) { return repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Student not found with id: " + id)); }
    public Student create(Student item) { return repository.save(item); }
    public void delete(Long id) { repository.delete(getById(id)); }
}
