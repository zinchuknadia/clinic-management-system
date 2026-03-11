package com.lpnu.MedicalClinic.service;

import com.lpnu.MedicalClinic.exceptions.PatientNotFoundException;
import com.lpnu.MedicalClinic.model.Patient;
import com.lpnu.MedicalClinic.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<Patient> getAllPatients() {
        return patientRepository.getAllPatients();
    }

    public Patient getPatientById(int id) {
        return patientRepository.getPatientById(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient with id=" + id + " does not exist"));
    }

    public Patient createPatient(Patient patient) {
        return patientRepository.addPatient(patient);
    }

    public Patient updatePatient(int id, Patient patient) {
        Patient updatedPatient = getPatientById(id);
        updatedPatient.setFirstName(patient.getFirstName());
        updatedPatient.setLastName(patient.getLastName());
        updatedPatient.setAge(patient.getAge());
        updatedPatient.setGender(patient.getGender());
        updatedPatient.setPhone(patient.getPhone());
        updatedPatient.setEmail(patient.getEmail());
        return patientRepository.updatePatient(id, updatedPatient);
    }

    public void deletePatient(int id) {
        Patient deletedPatient = getPatientById(id);
        patientRepository.deletePatient(id);
    }
}
