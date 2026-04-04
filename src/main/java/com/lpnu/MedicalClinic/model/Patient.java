package com.lpnu.MedicalClinic.model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Patient {
    @NotNull(message = "First name should not be empty")
    @Size(min = 1, max = 20, message = "First name should be between 1 and 20")
    private String firstName;
    private String lastName;
    @Min(value = 1, message = "Age must be greater than 0")
    @Max(value = 150, message = "Age must be smaller than 150")
    private int age;
    private String gender;
    @Pattern(regexp = "\\+\\d{1,3}-\\d{9,15}", message = "Incorrect phone pattern")
    private String phone;
    @NotNull(message = "Email can not be blank")
    @Email(message = "Incorrect email format")
    private String email;
    private List<Appointment> appointments = new ArrayList<>();
    private List<Payment> payments = new ArrayList<>();

    public Patient(String firstName, String lastName, int age, String gender, String phone, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.email = email;
    }
}
