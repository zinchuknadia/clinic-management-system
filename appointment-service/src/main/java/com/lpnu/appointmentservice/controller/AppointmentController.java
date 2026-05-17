package com.lpnu.appointmentservice.controller;

import com.lpnu.appointmentservice.model.Appointment;
import com.lpnu.appointmentservice.model.AppointmentStatus;
import com.lpnu.appointmentservice.model.dto.AppointmentResponseDTO;
import com.lpnu.appointmentservice.service.AppointmentService;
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
        return appointmentService.getAllAppointments(patientId, doctorId, status, pageable);
    }

    @GetMapping("/{id}")
    public AppointmentResponseDTO getAppointmentById(@PathVariable Long id) {
        return appointmentService.getAppointmentById(id);
    }

//    @PostMapping
//    public ResponseEntity<Appointment> createAppointment(@RequestBody Appointment appointment) {
//        Appointment createdAppointment = appointmentService.createAppointment(appointment);
//        return new ResponseEntity<>(createdAppointment, HttpStatus.CREATED);
//    }

//    @PutMapping("/{id}")
//    public ResponseEntity<Appointment> updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
//        Appointment updatedAppointment = appointmentService.updateAppointment(id, appointment);
//        return ResponseEntity.ok(updatedAppointment);
//    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDiagnosis(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.noContent().build();
    }
}
