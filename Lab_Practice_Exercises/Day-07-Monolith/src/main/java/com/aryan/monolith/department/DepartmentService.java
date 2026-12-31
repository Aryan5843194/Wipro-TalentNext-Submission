package com.aryan.monolith.department;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class DepartmentService {
    private final DepartmentRepository repository;
    public DepartmentService(DepartmentRepository repository) { this.repository = repository; }
    public List<Department> getAll() { return repository.findAll(); }
    public Department getById(Long id) { return repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Department not found with id: " + id)); }
    public Department create(Department item) { return repository.save(item); }
    public void delete(Long id) { repository.delete(getById(id)); }
}
