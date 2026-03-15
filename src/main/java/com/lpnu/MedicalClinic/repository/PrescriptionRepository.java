package com.lpnu.MedicalClinic.repository;

import com.lpnu.MedicalClinic.model.Prescription;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;

@Repository
public class PrescriptionRepository {
    private Map<Integer, Prescription> prescriptions = new HashMap<>();
    private int idCounter;

    public PrescriptionRepository() {
        this.prescriptions.put(1, new Prescription("Medication1", "3:1", "3/day", LocalDate.of(2024, 8, 21), LocalDate.of(2024, 12, 21),"instruction", 1));
        this.prescriptions.put(2, new Prescription("Medication2", "2:1", "1/day", LocalDate.of(2026, 8, 19), LocalDate.of(2027, 6, 19),"instruction", 2));
        this.prescriptions.put(3, new Prescription("Medication3", "5:1", "1/2day", LocalDate.of(2026, 1, 1), LocalDate.of(2026, 3, 1),"instruction", 3));
        idCounter = 3;
    }

    public List<Prescription> getAllPrescriptions() {
        return new ArrayList<>(prescriptions.values());
    }

    public Optional<Prescription> getPrescriptionById(int id) {
        return Optional.ofNullable(prescriptions.get(id));
    }

    public Prescription addPrescription(Prescription prescription) {
        this.prescriptions.put(++idCounter, prescription);
        return prescription;
    }

    public Prescription updatePrescription(int id, Prescription prescription) {
        this.prescriptions.replace(id, prescription);
        return prescriptions.get(id);
    }

    public void deletePrescription(int id) {
        this.prescriptions.remove(id);
    }
}
