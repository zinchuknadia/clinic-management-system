package com.lpnu.MedicalClinic.controller;

import com.lpnu.MedicalClinic.exceptions.ScheduleSlotNotFoundException;
import com.lpnu.MedicalClinic.model.ScheduleSlot;
import com.lpnu.MedicalClinic.model.dto.ErrorResponse;
import com.lpnu.MedicalClinic.model.dto.ScheduleSlotRequestDTO;
import com.lpnu.MedicalClinic.model.dto.ScheduleSlotResponseDTO;
import com.lpnu.MedicalClinic.service.ScheduleSlotService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/schedule-slots")
@RequiredArgsConstructor
public class ScheduleSlotController {
    private final ScheduleSlotService scheduleSlotService;

    @GetMapping
    public List<ScheduleSlotResponseDTO> getScheduleSlots() {
        List<ScheduleSlot> scheduleSlots = scheduleSlotService.getAllScheduleSlots();
        return scheduleSlots.stream().map(scheduleSlotService::toDTO).toList();
    }

    @GetMapping("/{id}")
    public ScheduleSlotResponseDTO getScheduleSlotById(@PathVariable Long id) {
        ScheduleSlot scheduleSlot = scheduleSlotService.getScheduleSlotById(id);
        return scheduleSlotService.toDTO(scheduleSlot);
    }

    @PostMapping
    public ResponseEntity<ScheduleSlotResponseDTO> createScheduleSlot(@RequestBody ScheduleSlotRequestDTO scheduleSlotRequest) {
        ScheduleSlot scheduleSlot = scheduleSlotService.createScheduleSlot(scheduleSlotService.toEntity(scheduleSlotRequest));
        return new ResponseEntity<>(scheduleSlotService.toDTO(scheduleSlot), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ScheduleSlot> updateScheduleSlot(@PathVariable Long id, @RequestBody ScheduleSlot scheduleSlot) {
        ScheduleSlot updatedScheduleSlot = scheduleSlotService.updateScheduleSlot(id, scheduleSlot);
        return ResponseEntity.ok(updatedScheduleSlot);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        scheduleSlotService.deleteScheduleSlot(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(ScheduleSlotNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleException(ScheduleSlotNotFoundException exception, HttpServletRequest request) {
        String path = request.getRequestURI();
        return new ErrorResponse("Not found", exception.getMessage(), path);
    }
}
