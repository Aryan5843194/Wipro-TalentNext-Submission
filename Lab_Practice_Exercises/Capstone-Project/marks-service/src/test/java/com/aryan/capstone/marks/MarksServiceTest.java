package com.aryan.capstone.marks;
import com.aryan.capstone.marks.model.Marks;
import com.aryan.capstone.marks.repository.MarksRepository;
import com.aryan.capstone.marks.service.MarksService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)
class MarksServiceTest {
    @Mock MarksRepository repository;
    @InjectMocks MarksService service;
    @Test
    void gradeCalculation() {
        assertEquals("A", service.calculateGrade(new Marks(1L, 1L, "Java", 92, 100)));
        assertEquals("B", service.calculateGrade(new Marks(1L, 1L, "Java", 80, 100)));
        assertEquals("F", service.calculateGrade(new Marks(1L, 1L, "Java", 30, 100)));
    }
    @Test
    void createSetsGradeBeforeSaving() {
        Marks marks = new Marks(1L, 1L, "Java", 92, 100);
        when(repository.save(any(Marks.class))).thenAnswer(inv -> inv.getArgument(0));
        assertEquals("A", service.create(marks).getGrade());
    }
}
