package com.lpnu.MedicalClinic.controller;

import com.lpnu.MedicalClinic.exceptions.DoctorNotFoundException;
import com.lpnu.MedicalClinic.model.Doctor;
import com.lpnu.MedicalClinic.model.dto.DoctorRequestDTO;
import com.lpnu.MedicalClinic.model.dto.DoctorResponseDTO;
import com.lpnu.MedicalClinic.model.dto.ErrorResponse;
import com.lpnu.MedicalClinic.service.DoctorService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {
    private final DoctorService doctorService;

    @GetMapping
    public Page<DoctorResponseDTO> getDoctors(
            @RequestParam(required = false) String specialization,
            @RequestParam(required = false) Double rating,
            Pageable pageable) {
        Page<Doctor> doctors = doctorService.getAllDoctors(specialization, rating, pageable);
        return doctors.map(doctorService::toDTO);
    }

    @GetMapping("/{id}")
    public DoctorResponseDTO getDoctorById(@PathVariable Long id) {
        Doctor doctor = doctorService.getDoctorById(id);
        return doctorService.toDTO(doctor);
    }

    @PostMapping
    public ResponseEntity<DoctorResponseDTO> createDoctor(@RequestBody DoctorRequestDTO doctorRequest) {
        Doctor doctor = doctorService.createDoctor(doctorService.toEntity(doctorRequest));
        return new ResponseEntity<>(doctorService.toDTO(doctor), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
        Doctor updatedDoctor = doctorService.updateDoctor(id, doctor);
        return ResponseEntity.ok(updatedDoctor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(DoctorNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleException(DoctorNotFoundException exception, HttpServletRequest request) {
        String path = request.getRequestURI();
        return new ErrorResponse("Not found", exception.getMessage(), path);
    }
}
