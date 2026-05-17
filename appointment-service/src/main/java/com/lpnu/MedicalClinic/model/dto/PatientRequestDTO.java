package com.lpnu.MedicalClinic.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PatientRequestDTO {
    @NotNull(message = "Name should not be empty")
    @Size(min = 1, max = 20, message = "Name should be between 1 and 20")
    @Schema(example = "Patient")
    private String name;

    @Min(value = 1, message = "Age must be greater than 0")
    @Max(value = 150, message = "Age must be smaller than 150")
    @Schema(example = "30")
    private int age;

    @NotNull(message = "Email can not be blank")
    @Email(message = "Incorrect email format")
    @Schema(example = "example@gmail.com")
    private String email;

    @Pattern(regexp = "\\+\\d{1,15}", message = "Incorrect phone pattern")
    private String phone;
}
