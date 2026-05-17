package com.lpnu.appointmentservice.client;

import com.lpnu.appointmentservice.model.dto.PatientDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "user-service",
        url = "http://localhost:8083"
)
public interface PatientClient {

    @GetMapping("/patients/{id}")
    PatientDto getPatient(@PathVariable Long id);
}