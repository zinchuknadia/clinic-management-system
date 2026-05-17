package com.lpnu.MedicalClinic.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorRequestDTO {
    @Schema(example = "Doctor")
    private String name;
    @Schema(description = "Medical specialization", example = "Surgery")
    private String specialization;
    @Schema(description = "Doctor rating", example = "5.0")
    private double rating;
}
