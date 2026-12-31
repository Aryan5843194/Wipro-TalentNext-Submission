package com.aryan.monolith.course;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class CourseService {
    private final CourseRepository repository;
    public CourseService(CourseRepository repository) { this.repository = repository; }
    public List<Course> getAll() { return repository.findAll(); }
    public Course getById(Long id) { return repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Course not found with id: " + id)); }
    public Course create(Course item) { return repository.save(item); }
    public void delete(Long id) { repository.delete(getById(id)); }
}
