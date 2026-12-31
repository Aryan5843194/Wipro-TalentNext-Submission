package com.aryan.capstone.course;
import com.aryan.capstone.course.model.Course;
import com.aryan.capstone.course.repository.CourseRepository;
import com.aryan.capstone.course.service.CourseService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class CourseServiceTest {
    @Mock CourseRepository repository;
    @InjectMocks CourseService service;
    @Test
    void getAllReturnsCourses() {
        when(repository.findAll()).thenReturn(List.of(new Course("Java Full Stack", "JAVA101", 4, "Faculty A")));
        assertEquals(1, service.getAll().size());
        assertEquals("JAVA101", service.getAll().get(0).getCode());
    }
}
