package com.aryan.capstone.student.service;
import com.aryan.capstone.student.kafka.StudentEventProducer;
import com.aryan.capstone.student.model.Student;
import com.aryan.capstone.student.repository.StudentRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class StudentService {
    private final StudentRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final StudentEventProducer eventProducer;
    public StudentService(StudentRepository repository, PasswordEncoder passwordEncoder,
                          StudentEventProducer eventProducer) {
        this.repository = repository; this.passwordEncoder = passwordEncoder; this.eventProducer = eventProducer;
    }
    public List<Student> getAll() { return repository.findAll(); }
    public Student getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Student not found: " + id));
    }
    public Student create(Student student) {
        if (repository.existsByEmail(student.getEmail()))
            throw new RuntimeException("Email already registered: " + student.getEmail());
        student.setPassword(passwordEncoder.encode(student.getPassword()));
        Student saved = repository.save(student);
        eventProducer.publish("STUDENT_CREATED", saved.getId(), saved.getEmail());
        return saved;
    }
    public Student update(Long id, Student data) {
        Student existing = getById(id);
        existing.setName(data.getName()); existing.setCourse(data.getCourse());
        Student saved = repository.save(existing);
        eventProducer.publish("STUDENT_UPDATED", saved.getId(), saved.getEmail());
        return saved;
    }
    public void delete(Long id) {
        Student existing = getById(id);
        repository.delete(existing);
        eventProducer.publish("STUDENT_DELETED", id, existing.getEmail());
    }
}
