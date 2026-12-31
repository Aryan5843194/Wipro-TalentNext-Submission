package com.aryan.student.service;
import com.aryan.student.dto.StudentRequest;
import com.aryan.student.entity.Student;
import com.aryan.student.exception.DuplicateEmailException;
import com.aryan.student.exception.StudentNotFoundException;
import com.aryan.student.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock private StudentRepository repository;          // fake repository
    @InjectMocks private StudentService service;         // real service, mock injected

    @Test void getByDepartment_returnsStudents() {
        Student s = new Student("Aryan Singh", "CSE", "aryan@example.com", 85);
        when(repository.findByDepartment("CSE")).thenReturn(List.of(s));
        List<Student> result = service.getByDepartment("CSE");
        assertEquals(1, result.size());
        assertEquals("Aryan Singh", result.get(0).getStudentName());
        verify(repository, times(1)).findByDepartment("CSE");
    }
    @Test void getStudentById_notFound_throwsException() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(StudentNotFoundException.class, () -> service.getStudentById(99L));
        verify(repository).findById(99L);
    }
    @Test void createStudent_duplicateEmail_throwsException() {
        StudentRequest req = new StudentRequest();
        req.setStudentName("Aryan Singh"); req.setDepartment("CSE");
        req.setEmail("aryan@example.com"); req.setMarks(85);
        when(repository.existsByEmail("aryan@example.com")).thenReturn(true);
        assertThrows(DuplicateEmailException.class, () -> service.createStudent(req));
        verify(repository, never()).save(any());
    }
    @Test void createStudent_valid_savesStudent() {
        StudentRequest req = new StudentRequest();
        req.setStudentName("Aryan Singh"); req.setDepartment("CSE");
        req.setEmail("aryan@example.com"); req.setMarks(85);
        Student saved = new Student("Aryan Singh", "CSE", "aryan@example.com", 85);
        saved.setStudentId(1L);
        when(repository.existsByEmail("aryan@example.com")).thenReturn(false);
        when(repository.save(any(Student.class))).thenReturn(saved);
        Student result = service.createStudent(req);
        assertEquals(1L, result.getStudentId());
        verify(repository, times(1)).save(any(Student.class));
    }
}
