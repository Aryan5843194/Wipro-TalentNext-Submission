package com.aryan.capstone.student;
import com.aryan.capstone.student.kafka.StudentEventProducer;
import com.aryan.capstone.student.model.*;
import com.aryan.capstone.student.repository.StudentRepository;
import com.aryan.capstone.student.service.StudentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock StudentRepository repository;
    @Mock PasswordEncoder passwordEncoder;
    @Mock StudentEventProducer eventProducer;
    @InjectMocks StudentService service;
    @Test
    void getByIdReturnsStudent() {
        Student s = new Student("Aryan Singh", "aryan@example.com", "hash", "CSE", Role.STUDENT);
        s.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(s));
        assertEquals("Aryan Singh", service.getById(1L).getName());
    }
    @Test
    void getByIdThrowsWhenMissing() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.getById(99L));
    }
    @Test
    void createEncodesPasswordAndPublishesEvent() {
        Student s = new Student("Aryan Singh", "aryan@example.com", "plain123", "CSE", Role.STUDENT);
        when(repository.existsByEmail(s.getEmail())).thenReturn(false);
        when(passwordEncoder.encode("plain123")).thenReturn("hashed");
        when(repository.save(s)).thenAnswer(inv -> { s.setId(1L); return s; });
        Student saved = service.create(s);
        assertEquals("hashed", saved.getPassword());
        verify(eventProducer).publish("STUDENT_CREATED", 1L, "aryan@example.com");
    }
}
