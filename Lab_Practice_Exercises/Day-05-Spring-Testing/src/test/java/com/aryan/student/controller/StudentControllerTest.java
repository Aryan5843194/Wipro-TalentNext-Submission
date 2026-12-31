package com.aryan.student.controller;
import com.aryan.student.entity.Student;
import com.aryan.student.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(StudentController.class)
class StudentControllerTest {
    @Autowired private MockMvc mockMvc;
    @MockBean private StudentService service;

    @Test void getByDepartment_returns200() throws Exception {
        when(service.getByDepartment("CSE"))
                .thenReturn(List.of(new Student("Aryan Singh", "CSE", "aryan@example.com", 85)));
        mockMvc.perform(get("/api/students/department/CSE"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].studentName").value("Aryan Singh"))
                .andExpect(jsonPath("$[0].marks").value(85));
    }
    @Test void createStudent_invalidEmail_returns400() throws Exception {
        String json = "{\"studentName\":\"Aryan Singh\",\"department\":\"CSE\",\"email\":\"not-an-email\",\"marks\":85}";
        mockMvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isBadRequest());
    }
    @Test void deleteStudent_returns200() throws Exception {
        mockMvc.perform(delete("/api/students/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Student deleted successfully"));
    }
}
