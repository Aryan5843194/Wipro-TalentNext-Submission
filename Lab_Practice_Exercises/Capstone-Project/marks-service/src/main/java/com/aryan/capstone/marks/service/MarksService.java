package com.aryan.capstone.marks.service;
import com.aryan.capstone.marks.model.Marks;
import com.aryan.capstone.marks.repository.MarksRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class MarksService {
    private final MarksRepository repository;
    public MarksService(MarksRepository repository) { this.repository = repository; }
    public List<Marks> getAll() { return repository.findAll(); }
    public List<Marks> getByStudentId(Long studentId) { return repository.findByStudentId(studentId); }
    public Marks getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Marks not found: " + id));
    }
    public Marks create(Marks marks) { marks.setGrade(calculateGrade(marks)); return repository.save(marks); }
    public Marks update(Long id, Marks data) {
        Marks existing = getById(id);
        existing.setSubject(data.getSubject());
        existing.setMarksObtained(data.getMarksObtained());
        existing.setTotalMarks(data.getTotalMarks());
        existing.setGrade(calculateGrade(existing));
        return repository.save(existing);
    }
    public void delete(Long id) { repository.delete(getById(id)); }
    public String calculateGrade(Marks marks) {
        double percent = (marks.getMarksObtained() / marks.getTotalMarks()) * 100;
        if (percent >= 90) return "A";
        if (percent >= 75) return "B";
        if (percent >= 60) return "C";
        if (percent >= 40) return "D";
        return "F";
    }
}
