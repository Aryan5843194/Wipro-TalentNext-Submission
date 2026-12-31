package com.aryan.studentservice.repository;
import com.aryan.studentservice.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByStudentNameContainingIgnoreCase(String value);
}
