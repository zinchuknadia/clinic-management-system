package com.lpnu.doctorservice.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleSlotRequestDTO {
    private Long doctorId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
