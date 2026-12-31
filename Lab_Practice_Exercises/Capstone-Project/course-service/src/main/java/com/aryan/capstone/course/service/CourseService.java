package com.aryan.capstone.course.service;
import com.aryan.capstone.course.model.Course;
import com.aryan.capstone.course.repository.CourseRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class CourseService {
    private final CourseRepository repository;
    public CourseService(CourseRepository repository) { this.repository = repository; }
    public List<Course> getAll() { return repository.findAll(); }
    public Course getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Course not found: " + id));
    }
    public Course create(Course course) { return repository.save(course); }
    public Course update(Long id, Course data) {
        Course existing = getById(id);
        existing.setTitle(data.getTitle()); existing.setCode(data.getCode());
        existing.setCredits(data.getCredits()); existing.setFacultyName(data.getFacultyName());
        return repository.save(existing);
    }
    public void delete(Long id) { repository.delete(getById(id)); }
}
