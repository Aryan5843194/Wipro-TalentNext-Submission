package com.aryan.kafka.controller;
import com.aryan.kafka.event.StudentEvent;
import com.aryan.kafka.producer.StudentEventProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/student-events")
public class StudentEventController {
    private final StudentEventProducer producer;
    public StudentEventController(StudentEventProducer producer) { this.producer = producer; }
    @PostMapping
    public ResponseEntity<String> publish(@RequestBody StudentEvent event) {
        event.setAction("CREATED");
        producer.sendStudentCreated(event);
        return ResponseEntity.ok("Student event published to Kafka topic student-events");
    }
}
