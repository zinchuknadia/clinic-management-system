package com.lpnu.MedicalClinic.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Patient {
    @Id
    @GeneratedValue
    private Long id;

    @NotNull(message = "Name should not be empty")
    @Size(min = 1, max = 20, message = "Name should be between 1 and 20")
    private String name;

    @Min(value = 1, message = "Age must be greater than 0")
    @Max(value = 150, message = "Age must be smaller than 150")
    private int age;

    @NotNull(message = "Email can not be blank")
    @Email(message = "Incorrect email format")
    private String email;

    @Pattern(regexp = "\\+\\d{1,3}-\\d{9,15}", message = "Incorrect phone pattern")
    private String phone;

    private int dailyRequestCount;
}
