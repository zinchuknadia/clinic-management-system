package com.lpnu.MedicalClinic.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Patient {
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String phone;
    private String email;
}
