package com.lpnu.MedicalClinic.model.dto;

import com.lpnu.MedicalClinic.model.ScheduleSlot;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorResponseDTO {
    private String name;
    private String specialization;
    private double rating;
    private List<ScheduleSlot> slots;
}
