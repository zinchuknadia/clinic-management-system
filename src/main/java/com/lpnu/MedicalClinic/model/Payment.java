package com.lpnu.MedicalClinic.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Payment {
//    private Long id;
    private BigDecimal amount;
    private String paymentMethod; //TODO: mame payment method enum
    private String paymentStatus; //TODO: enum
    private LocalDateTime paidAt;
    private int patientId;
    private int appointmentId;
}
