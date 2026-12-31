package com.aryan.capstone.student.kafka;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
@Component
public class StudentEventProducer {
    public static final String TOPIC = "student-events";
    private final KafkaTemplate<String, String> kafkaTemplate;
    public StudentEventProducer(KafkaTemplate<String, String> kafkaTemplate) { this.kafkaTemplate = kafkaTemplate; }
    // Simple JSON string event, e.g. {"eventType":"STUDENT_REGISTERED","studentId":1,"email":"a@b.com"}
    public void publish(String eventType, Long studentId, String email) {
        String event = "{\"eventType\":\"" + eventType + "\",\"studentId\":" + studentId
                + ",\"email\":\"" + email + "\"}";
        kafkaTemplate.send(TOPIC, String.valueOf(studentId), event);
    }
}
