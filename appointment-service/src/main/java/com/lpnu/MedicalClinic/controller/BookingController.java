package com.lpnu.MedicalClinic.controller;

import com.lpnu.MedicalClinic.exceptions.AppointmentLimitExceededException;
import com.lpnu.MedicalClinic.exceptions.AppointmentNotFoundException;
import com.lpnu.MedicalClinic.exceptions.SlotAlreadyBookedException;
import com.lpnu.MedicalClinic.model.Appointment;
import com.lpnu.MedicalClinic.model.ScheduleSlot;
import com.lpnu.MedicalClinic.model.dto.AppointmentRequestDTO;
import com.lpnu.MedicalClinic.model.dto.AppointmentResponseDTO;
import com.lpnu.MedicalClinic.model.dto.ErrorResponse;
import com.lpnu.MedicalClinic.model.dto.ScheduleSlotResponseDTO;
import com.lpnu.MedicalClinic.service.AppointmentService;
import com.lpnu.MedicalClinic.service.BookingService;
import com.lpnu.MedicalClinic.service.ScheduleSlotService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;
    private final AppointmentService appointmentService;
    private final ScheduleSlotService scheduleSlotService;

    @PostMapping("/book")
    public ResponseEntity<AppointmentResponseDTO> bookAppointment(@RequestBody AppointmentRequestDTO appointmentRequest) {
        Appointment appointment = bookingService.bookAppointment(
                appointmentRequest.getPatientId(),
                appointmentRequest.getSlotId());
        return ResponseEntity.ok(appointmentService.toDTO(appointment));
    }

    @PostMapping("/cancel")
    public ResponseEntity<AppointmentResponseDTO> cancelAppointment(@RequestParam Long appointmentId) {
        Appointment appointment = bookingService.cancelAppointment(appointmentId);
        return ResponseEntity.ok(appointmentService.toDTO(appointment));
    }

    @GetMapping("/available-slots/{doctorId}")
    public List<ScheduleSlotResponseDTO> getAvailableSlots(@PathVariable Long doctorId) {
        List<ScheduleSlot> availableSlots = bookingService.getAvailableSlots(doctorId);
        return availableSlots.stream().map(scheduleSlotService::toDTO).toList();
    }

    @ExceptionHandler(SlotAlreadyBookedException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleException(SlotAlreadyBookedException exception, HttpServletRequest request) {
        String path = request.getRequestURI();
        return new ErrorResponse("Bad request", exception.getMessage(), path);
    }

    @ExceptionHandler(AppointmentLimitExceededException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleException(AppointmentLimitExceededException exception, HttpServletRequest request) {
        String path = request.getRequestURI();
        return new ErrorResponse("Bad request", exception.getMessage(), path);
    }
}
