package com.example.student_service.service.impl;

import com.example.student_service.entity.Student;
import com.example.student_service.repository.StudentRepository;
import com.example.student_service.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
}