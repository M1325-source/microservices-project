package com.example.enrollment_service.controller;

import com.example.enrollment_service.entity.Enrollment;
import com.example.enrollment_service.repository.EnrollmentRepository;
import com.example.enrollment_service.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService service;
    private final EnrollmentRepository repository;

    @PostMapping
    public Enrollment enroll(@RequestBody Enrollment enrollment){
        return service.enrollStudent(enrollment);
    }

    @GetMapping
    public List<Enrollment> getAll(){
        return repository.findAll();
    }
    @GetMapping("/{id}")
    public Object getEnrollmentDetails(@PathVariable Long id){
        return service.getEnrollmentDetails(id);
    }
}