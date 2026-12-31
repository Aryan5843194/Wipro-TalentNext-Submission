package com.aryan.student.service;
import com.aryan.student.entity.Student;
import com.aryan.student.repository.StudentRepository;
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
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }
    public Student createStudent(Student student) { return repository.save(student); }
    public Student updateStudent(Long id, Student details) {
        Student s = getStudentById(id);
        s.setStudentName(details.getStudentName()); s.setDepartment(details.getDepartment());
        s.setEmail(details.getEmail()); s.setMarks(details.getMarks());
        return repository.save(s);
    }
    public void deleteStudent(Long id) { repository.delete(getStudentById(id)); }
    public List<Student> getByDepartment(String department) { return repository.findByDepartment(department); }
    public List<Student> searchByName(String name) { return repository.findByStudentNameContainingIgnoreCase(name); }
    public List<Student> getByMarksGreaterThan(int marks) { return repository.findByMarksGreaterThan(marks); }
    public List<Student> getTopStudents(String dept, int minMarks) { return repository.findTopStudents(dept, minMarks); }
}
