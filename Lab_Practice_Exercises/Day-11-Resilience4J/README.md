# Day 11 - Resilience4J Circuit Breaker

Author: Aryan Singh (2300030048) - Wipro TalentNext Full Stack practice.

## What I did
If course-service is down, student-service should not hang or crash. The
circuit breaker watches the Feign call and runs a fallback method instead.

## The three states (like a home MCB switch)
- CLOSED: normal. Calls go through, failures are counted.
- OPEN: too many failures (here: 50% of last 5 calls). Calls stop immediately
  and the fallback answer is returned - no waiting for timeouts.
- HALF-OPEN: after 10 seconds, a few test calls (3) are allowed. If they pass,
  back to CLOSED; if they fail, back to OPEN.

Config is in application.properties; `@CircuitBreaker(name="courseService",
fallbackMethod="coursesFallback")` is on the controller method.

## How to run
Use Day 09 setup (Eureka + services). This folder has the updated
student-service: `cd student-service && mvn spring-boot:run`.
Test: call GET /api/students/courses (works), stop course-service, call again
5 times - fallback message comes, and the circuit opens.

## Expected output
Fallback response: `[{"message":"Course service is down, please try after some time"}]`
Circuit state: GET http://localhost:8081/actuator/circuitbreakers
