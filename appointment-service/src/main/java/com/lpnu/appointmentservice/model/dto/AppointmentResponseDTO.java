package com.lpnu.appointmentservice.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentResponseDTO {
    private Long id;
    private Long patientId;
    private Long doctorId;
    private Long slotId;
    private String status;
    private LocalDateTime updatedAt;
    private LocalDateTime createdAt;
}
