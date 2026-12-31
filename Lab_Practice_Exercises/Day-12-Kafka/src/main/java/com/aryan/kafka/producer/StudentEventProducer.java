package com.aryan.kafka.producer;
import com.aryan.kafka.config.KafkaConfig;
import com.aryan.kafka.event.StudentEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
@Service
public class StudentEventProducer {
    private final KafkaTemplate<String, StudentEvent> kafkaTemplate;
    public StudentEventProducer(KafkaTemplate<String, StudentEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    public void sendStudentCreated(StudentEvent event) {
        kafkaTemplate.send(KafkaConfig.TOPIC, String.valueOf(event.getStudentId()), event);
        System.out.println("Event sent to Kafka: " + event.getStudentName());
    }
}
