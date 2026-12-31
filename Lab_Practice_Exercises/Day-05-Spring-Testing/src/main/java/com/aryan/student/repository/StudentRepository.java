package com.aryan.student.repository;
import com.aryan.student.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;
public interface StudentRepository extends JpaRepository<Student, Long> {
    // Derived query methods - Spring writes the query from the method name
    List<Student> findByDepartment(String department);
    List<Student> findByStudentName(String studentName);
    List<Student> findByStudentNameContainingIgnoreCase(String studentName);
    List<Student> findByMarksGreaterThan(int marks);
    Optional<Student> findByEmail(String email);
    boolean existsByEmail(String email);
    Page<Student> findByDepartment(String department, Pageable pageable);
    // Custom JPQL query (works on entity/fields, not table/columns)
    @Query("SELECT s FROM Student s WHERE s.department = :dept AND s.marks >= :minMarks ORDER BY s.marks DESC")
    List<Student> findTopStudents(@Param("dept") String dept, @Param("minMarks") int minMarks);
    @Query("SELECT COUNT(s) FROM Student s WHERE s.department = :dept")
    long countByDepartmentName(@Param("dept") String dept);
}
