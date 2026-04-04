package com.lpnu.MedicalClinic.service;

import com.lpnu.MedicalClinic.exceptions.DiagnosisNotFoundException;
import com.lpnu.MedicalClinic.model.Diagnosis;
import com.lpnu.MedicalClinic.repository.DiagnosisRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DiagnosisService {
    private final DiagnosisRepository diagnosisRepository;

    public DiagnosisService(DiagnosisRepository diagnosisRepository) {
        this.diagnosisRepository = diagnosisRepository;
    }

    public List<Diagnosis> getAllDiagnosis() {
        return diagnosisRepository.getAllDiagnosis();
    }

    public Diagnosis getDiagnosisById(int id) {
        return diagnosisRepository.getDiagnosisById(id)
                .orElseThrow(() -> new DiagnosisNotFoundException("Diagnosis with id " + id + " does not exist"));
    }

    public Diagnosis createDiagnosis(Diagnosis diagnosis) {
        return diagnosisRepository.addDiagnosis(diagnosis);
    }

    public Diagnosis updateDiagnosis(int id, Diagnosis diagnosis) {
        Diagnosis updatedDiagnosis = getDiagnosisById(id);
        return diagnosisRepository.updateDiagnosis(id, diagnosis);
    }

    public void deleteDiagnosis(int id) {
        Diagnosis diagnosis = getDiagnosisById(id);
        diagnosisRepository.deleteDiagnosis(id);
    }
}
