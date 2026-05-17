package com.lpnu.appointmentservice.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentRequestDTO {
    @Schema(description = "Patient id", example = "1")
    private Long patientId;
    @Schema(description = "Time slot id", example = "1")
    private Long slotId;
}
