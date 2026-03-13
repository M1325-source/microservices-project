package com.example.enrollment_service.service;

import com.example.enrollment_service.client.CourseClient;
import com.example.enrollment_service.client.StudentClient;
import com.example.enrollment_service.entity.Enrollment;
import com.example.enrollment_service.model.Course;
import com.example.enrollment_service.model.Student;
import com.example.enrollment_service.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;


@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository repository;
    private final StudentClient studentClient;
    private final CourseClient courseClient;

    public Enrollment enrollStudent(Enrollment enrollment){

        studentClient.getStudentById(enrollment.getStudentId());
        courseClient.getCourseById(enrollment.getCourseId());

        return repository.save(enrollment);
    }
    public Map<String,Object> getEnrollmentDetails(Long id){

        Enrollment enrollment = repository.findById(id).orElseThrow();

        Student student = studentClient.getStudentById(enrollment.getStudentId());
        Course course = courseClient.getCourseById(enrollment.getCourseId());

        Map<String,Object> result = new HashMap<>();
        result.put("enrollmentId", enrollment.getId());
        result.put("student", student);
        result.put("course", course);

        return result;
    }
}