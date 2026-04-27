package com.lpnu.MedicalClinic.controller;

import com.lpnu.MedicalClinic.exceptions.AppointmentNotFoundException;
import com.lpnu.MedicalClinic.model.Appointment;
import com.lpnu.MedicalClinic.model.AppointmentStatus;
import com.lpnu.MedicalClinic.model.dto.AppointmentResponseDTO;
import com.lpnu.MedicalClinic.model.dto.ErrorResponse;
import com.lpnu.MedicalClinic.service.AppointmentService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {
    private final AppointmentService appointmentService;

    @GetMapping
    public Page<AppointmentResponseDTO> getAllAppointments(
            @RequestParam(required = false) Long patientId,
            @RequestParam(required = false) Long doctorId,
            @RequestParam(required = false) AppointmentStatus status,
            Pageable pageable
    ) {
        Page<Appointment> appointments = appointmentService.getAllAppointments(patientId, doctorId, status, pageable);
        return appointments.map(appointmentService::toDTO);
    }

    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id) {
        return appointmentService.getAppointmentById(id);
    }

    @PostMapping
    public ResponseEntity<Appointment> createAppointment(@RequestBody Appointment appointment) {
        Appointment createdAppointment = appointmentService.createAppointment(appointment);
        return new ResponseEntity<>(createdAppointment, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
        Appointment updatedAppointment = appointmentService.updateAppointment(id, appointment);
        return ResponseEntity.ok(updatedAppointment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDiagnosis(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(AppointmentNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleException(AppointmentNotFoundException exception, HttpServletRequest request) {
        String path = request.getRequestURI();
        return new ErrorResponse("Not found", exception.getMessage(), path);
    }
}
