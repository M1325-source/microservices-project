package com.example.enrollment_service.model;

import lombok.Data;

@Data
public class Course {

    private Long id;
    private String title;
    private String duration;
    private double fee;

}