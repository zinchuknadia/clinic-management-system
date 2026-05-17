package com.lpnu.appointmentservice.client;

import com.lpnu.appointmentservice.model.dto.DoctorDto;
import com.lpnu.appointmentservice.model.dto.ScheduleSlotDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(
        name = "doctor-service",
        url = "http://localhost:8082"
)
public interface DoctorClient {

    @GetMapping("/doctors/{id}")
    DoctorDto getDoctor(@PathVariable Long id);

    @GetMapping("/schedule-slots/{id}")
    ScheduleSlotDto getSlot(@PathVariable Long id);

    @PostMapping("/schedule-slots/{id}/reserve")
    void reserve(@PathVariable Long id);

    @PostMapping("/schedule-slots")
    void save(ScheduleSlotDto slot);
}
