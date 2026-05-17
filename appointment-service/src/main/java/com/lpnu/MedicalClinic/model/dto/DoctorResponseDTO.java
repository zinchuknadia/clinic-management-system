package com.lpnu.MedicalClinic.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorResponseDTO {
    private Long id;
    private String name;
    private String specialization;
    private double rating;
    private List<ScheduleSlotResponseDTO> slots;
}
