package com.aryan.capstone.marks.kafka;
import org.slf4j.*;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
@Component
public class StudentEventConsumer {
    private static final Logger log = LoggerFactory.getLogger(StudentEventConsumer.class);
    // Consumes events published by student-service on topic "student-events".
    // Notification note: in a full system this is where an email/SMS/push
    // notification service would be called, e.g. "Welcome, your account is
    // created" on STUDENT_REGISTERED. For this lab we log the event, which
    // is enough to prove producer -> Kafka -> consumer flow in the demo.
    @KafkaListener(topics = "student-events", groupId = "marks-group")
    public void consume(String event) {
        log.info("Received student event: {}", event);
        // TODO (extension): send welcome notification to the student here.
    }
}
