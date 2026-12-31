package com.aryan.capstone.marks.client;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Component;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;
@Component
public class StudentClient {
    private final RestTemplate restTemplate;
    public StudentClient(RestTemplate restTemplate) { this.restTemplate = restTemplate; }
    // Resilience4J: if student-service is down or slow, fallback method runs
    // instead of failing the full request. Config is in application.properties.
    @CircuitBreaker(name = "studentService", fallbackMethod = "studentFallback")
    public String getStudent(Long studentId, String authHeader) {
        // Forward the caller's JWT, because student-service endpoints are secured.
        HttpHeaders headers = new HttpHeaders();
        if (authHeader != null) headers.set("Authorization", authHeader);
        return restTemplate.exchange("http://localhost:8081/api/students/" + studentId,
                HttpMethod.GET, new HttpEntity<>(headers), String.class).getBody();
    }
    public String studentFallback(Long studentId, String authHeader, Throwable throwable) {
        return "{\"message\":\"Student service is not available right now. Showing marks only.\",\"studentId\":"
                + studentId + "}";
    }
}
