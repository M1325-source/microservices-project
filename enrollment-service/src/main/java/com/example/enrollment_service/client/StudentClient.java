package com.example.enrollment_service.client;

import com.example.enrollment_service.model.Student;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "student-service")
public interface StudentClient {

    @GetMapping("/students/{id}")
    Student getStudentById(@PathVariable Long id);

}