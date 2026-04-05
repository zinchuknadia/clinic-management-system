package com.lpnu.MedicalClinic.service;

import com.lpnu.MedicalClinic.exceptions.DoctorNotFoundException;
import com.lpnu.MedicalClinic.model.Doctor;
import com.lpnu.MedicalClinic.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepository doctorRepository;

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new DoctorNotFoundException("Doctor with id " + id + " does not exist"));
    }

    public Doctor createDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public Doctor updateDoctor(Long id, Doctor doctor) {
        Doctor updatedDoctor = getDoctorById(id);
        //TODO: update doctor fields
        return doctorRepository.save(updatedDoctor);
    }

    public void deleteDoctor(Long id) {
        Doctor doctor = getDoctorById(id);
        doctorRepository.deleteById(id);
    }
}
