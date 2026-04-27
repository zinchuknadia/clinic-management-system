package com.lpnu.MedicalClinic.service;

import com.lpnu.MedicalClinic.exceptions.PatientNotFoundException;
import com.lpnu.MedicalClinic.model.Patient;
import com.lpnu.MedicalClinic.model.dto.PatientRequestDTO;
import com.lpnu.MedicalClinic.model.dto.PatientResponseDTO;
import com.lpnu.MedicalClinic.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Patient getPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient with id " + id + " does not exist"));
    }

    public PatientResponseDTO createPatient(PatientRequestDTO patientRequest) {
        Patient patient = new Patient();
        patient.setName(patientRequest.getName());
        patient.setAge(patientRequest.getAge());
        patient.setEmail(patientRequest.getEmail());
        patient.setPhone(patientRequest.getPhone());

        patientRepository.save(patient);

        return new PatientResponseDTO(
                patient.getName(),
                patient.getAge(),
                patient.getEmail(),
                patient.getPhone()
        );
    }

    public Patient updatePatient(Long id, Patient patient) {
        Patient updatedPatient = getPatientById(id);
        //TODO: update patient fields
        return patientRepository.save(updatedPatient);
    }

    public void deletePatient(Long id) {
        Patient deletedPatient = getPatientById(id);
        patientRepository.deleteById(id);
    }
}
