package com.lpnu.MedicalClinic.controller;

import com.lpnu.MedicalClinic.exceptions.DiagnosisNotFoundException;
import com.lpnu.MedicalClinic.model.Diagnosis;
import com.lpnu.MedicalClinic.model.dto.ErrorResponse;
import com.lpnu.MedicalClinic.service.DiagnosisService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/diagnosis")
public class DiagnosisController {
    private final DiagnosisService diagnosisService;

    public DiagnosisController(DiagnosisService diagnosisService) {
        this.diagnosisService = diagnosisService;
    }

    @GetMapping
    public List<Diagnosis> getAllDiagnosis() {
        return diagnosisService.getAllDiagnosis();
    }

    @GetMapping("/{id}")
    public Diagnosis getDiagnosisById(@PathVariable int id) {
        return diagnosisService.getDiagnosisById(id);
    }

    @PostMapping
    public ResponseEntity<Diagnosis> createDiagnosis(@RequestBody Diagnosis diagnosis) {
        Diagnosis createdDiagnosis = diagnosisService.createDiagnosis(diagnosis);
        return new ResponseEntity<>(createdDiagnosis, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Diagnosis> updateDiagnosis(@PathVariable int id, @RequestBody Diagnosis diagnosis) {
        Diagnosis updatedDiagnosis = diagnosisService.updateDiagnosis(id, diagnosis);
        return ResponseEntity.ok(updatedDiagnosis);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDiagnosis(@PathVariable int id) {
        diagnosisService.deleteDiagnosis(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(DiagnosisNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleException(DiagnosisNotFoundException exception, HttpServletRequest request) {
        String path = request.getRequestURI();
        return new ErrorResponse("Not found", exception.getMessage(), path);
    }
}

