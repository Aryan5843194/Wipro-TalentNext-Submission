package com.aryan.student.service;
import com.aryan.student.entity.Student;
import com.aryan.student.repository.StudentRepository;
import com.aryan.student.exception.*;
import com.aryan.student.dto.StudentRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class StudentService {
    private final StudentRepository repository;
    public StudentService(StudentRepository repository) { this.repository = repository; }
    public Page<Student> getAllStudents(Pageable pageable) { return repository.findAll(pageable); }
    public Student getStudentById(Long id) {
        return repository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
    }
    public Student createStudent(StudentRequest req) {
        if (repository.existsByEmail(req.getEmail()))
            throw new DuplicateEmailException("Email already exists: " + req.getEmail());
        if (req.getMarks() < 0 || req.getMarks() > 100)
            throw new InvalidMarksException("Marks must be between 0 and 100");
        Student s = new Student(req.getStudentName(), req.getDepartment(), req.getEmail(), req.getMarks());
        return repository.save(s);
    }
    public Student updateStudent(Long id, StudentRequest req) {
        Student s = getStudentById(id);
        if (!s.getEmail().equals(req.getEmail()) && repository.existsByEmail(req.getEmail()))
            throw new DuplicateEmailException("Email already exists: " + req.getEmail());
        s.setStudentName(req.getStudentName()); s.setDepartment(req.getDepartment());
        s.setEmail(req.getEmail()); s.setMarks(req.getMarks());
        return repository.save(s);
    }
    public void deleteStudent(Long id) { repository.delete(getStudentById(id)); }
    public List<Student> getByDepartment(String department) { return repository.findByDepartment(department); }
    public List<Student> searchByName(String name) { return repository.findByStudentNameContainingIgnoreCase(name); }
    public List<Student> getByMarksGreaterThan(int marks) { return repository.findByMarksGreaterThan(marks); }
    public List<Student> getTopStudents(String dept, int minMarks) { return repository.findTopStudents(dept, minMarks); }
}
