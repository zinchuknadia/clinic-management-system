package com.lpnu.MedicalClinic.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Appointment {
//    private Long id;
    private int doctorId;
    private int patientId;
    private int diagnosisId;
    private int prescriptionId;
    private int paymentId;
    private LocalDateTime dateTime;
    private String status; //TODO: make status enum
    private String reason;
    private String room;
    private String notes;
}
