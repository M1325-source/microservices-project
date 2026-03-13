package com.example.enrollment_service.client;

import com.example.enrollment_service.model.Course;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "course-service")
public interface CourseClient {

    @GetMapping("/courses/{id}")
    Course getCourseById(@PathVariable Long id);

}