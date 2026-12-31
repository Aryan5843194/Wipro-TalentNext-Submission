package com.aryan.studentservice.client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import java.util.Map;
// name = service name in Eureka. No IP/port needed - LoadBalancer picks an instance.
@FeignClient(name = "course-service")
public interface CourseClient {
    @GetMapping("/api/courses")
    List<Map<String, Object>> getAllCourses();
}
