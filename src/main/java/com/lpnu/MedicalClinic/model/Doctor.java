package com.lpnu.MedicalClinic.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Doctor {
//    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String specialization;
    private String department;
    private Integer yearsOfExperience;
    private List<Appointment> appointments = new ArrayList<>();

    public Doctor(String firstName, String lastName, String email, String phone, String specialization, String department, Integer yearsOfExperience) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.specialization = specialization;
        this.department = department;
        this.yearsOfExperience = yearsOfExperience;
    }
}
