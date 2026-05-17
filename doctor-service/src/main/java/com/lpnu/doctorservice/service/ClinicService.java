package com.lpnu.doctorservice.service;

import com.lpnu.doctorservice.exceptions.ClinicNotFoundException;
import com.lpnu.doctorservice.model.Clinic;
import com.lpnu.doctorservice.repository.ClinicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClinicService {
    private final ClinicRepository clinicRepository;

    public List<Clinic> getAllClinics() {
        return clinicRepository.findAll();
    }

    public Clinic getClinicById(Long id) {
        return clinicRepository.findById(id)
                .orElseThrow(() -> new ClinicNotFoundException("Clinic with id " + id + " does not exist"));
    }

    public Clinic createClinic(Clinic clinic) {
        return clinicRepository.save(clinic);
    }

    public Clinic updateClinic(Long id, Clinic clinic) {
        Clinic updatedClinic = getClinicById(id);
        //TODO: update clinic fields
        return clinicRepository.save(updatedClinic);
    }

    public void deleteClinic(Long id) {
        Clinic clinic = getClinicById(id);
        clinicRepository.deleteById(id);
    }
}
