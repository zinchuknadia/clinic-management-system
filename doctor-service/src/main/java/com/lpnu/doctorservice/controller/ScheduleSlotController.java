package com.lpnu.doctorservice.controller;

import com.lpnu.doctorservice.exceptions.ScheduleSlotNotFoundException;
import com.lpnu.doctorservice.exceptions.SlotAlreadyBookedException;
import com.lpnu.doctorservice.model.ScheduleSlot;
import com.lpnu.doctorservice.model.dto.ErrorResponse;
import com.lpnu.doctorservice.model.dto.ScheduleSlotRequestDTO;
import com.lpnu.doctorservice.model.dto.ScheduleSlotResponseDTO;
import com.lpnu.doctorservice.service.ScheduleSlotService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/schedule-slots")
@RequiredArgsConstructor
public class ScheduleSlotController {
    private final ScheduleSlotService scheduleSlotService;

    @GetMapping
    public Page<ScheduleSlotResponseDTO> getScheduleSlots(
            @RequestParam(required = false) Long doctorId,
            @RequestParam(required = false) boolean isAvailable,
            Pageable pageable) {
        Page<ScheduleSlot> scheduleSlots = scheduleSlotService.getAllScheduleSlots(doctorId, isAvailable, pageable);
        return scheduleSlots.map(scheduleSlotService::toDTO);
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

    @PostMapping("/{id}/reserve")
    public ResponseEntity<ScheduleSlotResponseDTO> reserveScheduleSlot(@PathVariable Long id) {
        ScheduleSlot scheduleSlot = scheduleSlotService.getScheduleSlotById(id);
        scheduleSlotService.reserve(scheduleSlot);
        return new ResponseEntity<>(scheduleSlotService.toDTO(scheduleSlot), HttpStatus.OK);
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

    @ExceptionHandler(SlotAlreadyBookedException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleException(SlotAlreadyBookedException exception, HttpServletRequest request) {
        String path = request.getRequestURI();
        return new ErrorResponse("Bad request", exception.getMessage(), path);
    }
}
