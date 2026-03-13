package com.example.course_service.controller;

import com.example.course_service.entity.Course;
import com.example.course_service.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseRepository repository;

    @PostMapping
    public Course createCourse(@RequestBody Course course){
        return repository.save(course);
    }

    @GetMapping
    public List<Course> getAll(){
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Course getById(@PathVariable Long id){
        return repository.findById(id).orElse(null);
    }
}