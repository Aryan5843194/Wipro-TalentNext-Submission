package com.aryan.marksservice.service;
import com.aryan.marksservice.entity.Marks;
import com.aryan.marksservice.repository.MarksRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class MarksService {
    private final MarksRepository repository;
    public MarksService(MarksRepository repository) { this.repository = repository; }
    public List<Marks> getAll() { return repository.findAll(); }
    public Marks getById(Long id) { return repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Marks not found with id: " + id)); }
    public Marks create(Marks item) { return repository.save(item); }
    public Marks update(Long id, Marks item) { item.setMarksId(id); return repository.save(item); }
    public void delete(Long id) { repository.delete(getById(id)); }
}
