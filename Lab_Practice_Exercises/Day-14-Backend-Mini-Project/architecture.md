# Architecture Notes

Author: Aryan Singh (2300030048)

Request flow for `GET http://localhost:8080/api/students/courses`:
1. Client sends the request to the API Gateway (8080).
2. Gateway matches path /api/students/** and asks Eureka for student-service.
3. LoadBalancer picks one student-service instance; request is forwarded.
4. Student service calls course-service through the Feign client, again using
   Eureka + LoadBalancer - no hard-coded IP or port anywhere.
5. If course-service is down, the Resilience4J circuit breaker returns the
   fallback message quickly instead of hanging.
6. When a student is created, a `student-events` message goes to Kafka;
   consumers process it in the background (welcome email, reports).

Why this design: each service can be developed, deployed and scaled alone;
the gateway hides internal ports; Eureka removes hard-coded addresses;
the circuit breaker stops one failure from spreading; Kafka keeps slow work
out of the request path.
