package com.aryan.courseservice.service;
import com.aryan.courseservice.entity.Course;
import com.aryan.courseservice.repository.CourseRepository;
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
    public Course update(Long id, Course item) { item.setCourseId(id); return repository.save(item); }
    public void delete(Long id) { repository.delete(getById(id)); }
}
