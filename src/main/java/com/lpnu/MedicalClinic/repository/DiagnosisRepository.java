package com.lpnu.MedicalClinic.repository;

import com.lpnu.MedicalClinic.model.Diagnosis;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;

@Repository
public class DiagnosisRepository {
    private Map<Integer, Diagnosis> diagnosisMap = new HashMap<>();
    private int idCounter;

    public DiagnosisRepository() {
        this.diagnosisMap.put(1, new Diagnosis("Description", "Sev-1", LocalDate.now(), false, 1));
        this.diagnosisMap.put(2, new Diagnosis("Description", "Sev-3", LocalDate.now(), true, 2));
        this.diagnosisMap.put(3, new Diagnosis("Description", "Sev-4", LocalDate.now(), false, 3));
        idCounter = 3;
    }

    public List<Diagnosis> getAllDiagnosis() {
        return new ArrayList<>(diagnosisMap.values());
    }

    public Optional<Diagnosis> getDiagnosisById(int id) {
        return Optional.ofNullable(diagnosisMap.get(id));
    }

    public Diagnosis addDiagnosis(Diagnosis diagnosis) {
        this.diagnosisMap.put(++idCounter, diagnosis);
        return diagnosis;
    }

    public Diagnosis updateDiagnosis(int id, Diagnosis diagnosis) {
        this.diagnosisMap.replace(id, diagnosis);
        return diagnosisMap.get(id);
    }

    public void deleteDiagnosis(int id) {
        this.diagnosisMap.remove(id);
    }
}
