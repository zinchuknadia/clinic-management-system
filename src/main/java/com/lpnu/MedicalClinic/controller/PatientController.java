package com.lpnu.MedicalClinic.controller;

import com.lpnu.MedicalClinic.exceptions.EmailAlreadyExistsException;
import com.lpnu.MedicalClinic.exceptions.PatientNotFoundException;
import com.lpnu.MedicalClinic.model.Patient;
import com.lpnu.MedicalClinic.model.dto.ErrorResponse;
import com.lpnu.MedicalClinic.model.dto.PatientRequestDTO;
import com.lpnu.MedicalClinic.model.dto.PatientResponseDTO;
import com.lpnu.MedicalClinic.service.PatientService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
@Validated
public class PatientController {
    private final PatientService patientService;

    @GetMapping
    public Page<PatientResponseDTO> getAllPatients(Pageable pageable) {
        Page<Patient> patients = patientService.getAllPatients(pageable);
        return patients.map(patientService::toDTO);
    }

    @GetMapping("/{id}")
    public PatientResponseDTO getPatientById(@PathVariable @Min(1) Long id) {
        Patient patient = patientService.getPatientById(id);
        return patientService.toDTO(patient);
    }

    @PostMapping
    public ResponseEntity<PatientResponseDTO> createPatient(@Valid @RequestBody PatientRequestDTO patientRequest) {
        Patient patient = patientService.createPatient(patientService.toEntity(patientRequest));
        return new ResponseEntity<>(patientService.toDTO(patient), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable @Min(1) Long id, @Valid @RequestBody Patient patient) {
        Patient updatedPatient = patientService.updatePatient(id, patient);
        return ResponseEntity.ok(updatedPatient);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable @Min(1) Long id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleException(EmailAlreadyExistsException exception, HttpServletRequest request) {
        String path = request.getRequestURI();
        return new ErrorResponse("Bad request", exception.getMessage(), path);
    }
}
