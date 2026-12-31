# Day 12 - Kafka Producer and Consumer

Author: Aryan Singh (2300030048) - Wipro TalentNext Full Stack practice.

## What I did
Kafka is for async messages: student-service publishes a "student created"
event, and other services (email, reports) consume it later, without waiting.
- Topic: `student-events`. Producer uses `KafkaTemplate`.
- Consumer uses `@KafkaListener` with group id `student-group`.
- Messages are JSON (JsonSerializer / JsonDeserializer).

## How to run
1. Start Kafka: `docker compose up -d` (in this folder). Wait ~30 seconds.
   No Docker? Download Kafka from kafka.apache.org, then run Zookeeper and
   Kafka server from its bin folder.
2. Run the app: `mvn spring-boot:run`
3. Publish: POST http://localhost:8084/api/student-events with
   `{"studentId":1,"studentName":"Aryan Singh","department":"CSE"}`
4. Stop Kafka later: `docker compose down`

## Expected output
API returns "Student event published to Kafka topic student-events".
Console shows "Event sent to Kafka: Aryan Singh" and then
"Event received from Kafka: studentId=1, name=Aryan Singh, action=CREATED".
