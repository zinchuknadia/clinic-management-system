package com.lpnu.MedicalClinic.controller;

import com.lpnu.MedicalClinic.exceptions.ScheduleSlotNotFoundException;
import com.lpnu.MedicalClinic.model.ScheduleSlot;
import com.lpnu.MedicalClinic.model.dto.ErrorResponse;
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
    public List<ScheduleSlot> getScheduleSlots() {
        return scheduleSlotService.getAllScheduleSlots();
    }

    @GetMapping("/{id}")
    public ScheduleSlot getScheduleSlotById(@PathVariable Long id) {
        return scheduleSlotService.getScheduleSlotById(id);
    }

    @PostMapping
    public ResponseEntity<ScheduleSlot> createScheduleSlot(@RequestBody ScheduleSlot scheduleSlot) {
        ScheduleSlot createdScheduleSlot = scheduleSlotService.createScheduleSlot(scheduleSlot);
        return new ResponseEntity<>(createdScheduleSlot, HttpStatus.CREATED);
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
