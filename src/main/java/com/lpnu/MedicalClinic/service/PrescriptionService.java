package com.lpnu.MedicalClinic.service;

import com.lpnu.MedicalClinic.exceptions.PrescriptionNotFoundException;
import com.lpnu.MedicalClinic.model.Prescription;
import com.lpnu.MedicalClinic.repository.PrescriptionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrescriptionService {
    private final PrescriptionRepository prescriptionRepository;

    public PrescriptionService(PrescriptionRepository prescriptionRepository) {
        this.prescriptionRepository = prescriptionRepository;
    }

    public List<Prescription> getAllPrescriptions() {
        return prescriptionRepository.getAllPrescriptions();
    }

    public Prescription getPrescriptionById(int id) {
        return prescriptionRepository.getPrescriptionById(id)
                .orElseThrow(() -> new PrescriptionNotFoundException("Prescription with id " + id + " does not exist"));
    }

    public Prescription createPrescription(Prescription prescription) {
        return prescriptionRepository.addPrescription(prescription);
    }

    public Prescription updatePrescription(int id, Prescription prescription) {
        Prescription updatedPrescription = getPrescriptionById(id);
        return prescriptionRepository.updatePrescription(id, prescription);
    }

    public void deletePrescription(int id) {
        Prescription deletedPrescription = getPrescriptionById(id);
        prescriptionRepository.deletePrescription(id);
    }
}
