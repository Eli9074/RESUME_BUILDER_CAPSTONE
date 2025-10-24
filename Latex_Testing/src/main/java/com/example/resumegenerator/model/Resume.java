package com.example.resumegenerator.model;

import lombok.Data;

@Data
public class Resume {
    private String fullName;
    private String email;
    private String phone;
    private String address;
    private String summary;
    private String education;
    private String experience;
    private String skills;
    private String certifications;
}