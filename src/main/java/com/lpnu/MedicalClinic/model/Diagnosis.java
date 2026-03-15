package com.lpnu.MedicalClinic.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Diagnosis {
    private String description;
    private String severityLevel; //TODO: make severityLevel enum
    private LocalDate diagnosedAt;
    private Boolean chronicCondition;

    public Diagnosis(String description, String severityLevel, Boolean chronicCondition) {
        this.description = description;
        this.severityLevel = severityLevel;
        this.diagnosedAt = LocalDate.now();
        this.chronicCondition = chronicCondition;
    }
}
