package com.edutech.Edutech_backend.dto;

import lombok.Data;

@Data
public class StudentRequest {
    private String fullName;
    private String email;
    private String password;
    private String className;
    private String schoolName;
}
