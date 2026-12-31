package com.aryan.kafka.consumer;
import com.aryan.kafka.config.KafkaConfig;
import com.aryan.kafka.event.StudentEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
@Service
public class StudentEventConsumer {
    @KafkaListener(topics = KafkaConfig.TOPIC, groupId = "student-group")
    public void consume(StudentEvent event) {
        System.out.println("Event received from Kafka: studentId=" + event.getStudentId()
                + ", name=" + event.getStudentName() + ", action=" + event.getAction());
        // Real use: send welcome email, update reports, etc.
    }
}
