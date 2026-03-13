package com.example.enrollment_service.model;

import lombok.Data;

@Data
public class Student {

    private Long id;
    private String name;
    private String email;
    private String department;

}