package com.lpnu.MedicalClinic.service;

import com.lpnu.MedicalClinic.exceptions.EmailAlreadyExistsException;
import com.lpnu.MedicalClinic.exceptions.PatientNotFoundException;
import com.lpnu.MedicalClinic.model.Patient;
import com.lpnu.MedicalClinic.model.dto.PatientRequestDTO;
import com.lpnu.MedicalClinic.model.dto.PatientResponseDTO;
import com.lpnu.MedicalClinic.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    public Page<Patient> getAllPatients(Pageable pageable) {
        return patientRepository.findAll(pageable);
    }

    public Patient getPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient with id " + id + " does not exist"));
    }

    public Patient createPatient(Patient patient) {
        if(patientRepository.existsByEmail(patient.getEmail())) {
            throw new EmailAlreadyExistsException("Patient with such email already exists");
        }
        return patientRepository.save(patient);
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

    public Patient toEntity(PatientRequestDTO patientRequest) {
        Patient patient = new Patient();
        patient.setName(patientRequest.getName());
        patient.setAge(patientRequest.getAge());
        patient.setEmail(patientRequest.getEmail());
        patient.setPhone(patientRequest.getPhone());
        return patient;
    }

    public PatientResponseDTO toDTO(Patient patient) {
        PatientResponseDTO patientResponseDTO = new PatientResponseDTO();
        patientResponseDTO.setId(patient.getId());
        patientResponseDTO.setName(patient.getName());
        patientResponseDTO.setAge(patient.getAge());
        patientResponseDTO.setEmail(patient.getEmail());
        patientResponseDTO.setPhone(patient.getPhone());
        return patientResponseDTO;
    }
}
