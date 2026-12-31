package com.aryan.marksservice.repository;
import com.aryan.marksservice.entity.Marks;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MarksRepository extends JpaRepository<Marks, Long> {
    List<Marks> findByStudentNameContainingIgnoreCase(String value);
}
