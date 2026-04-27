package com.lpnu.MedicalClinic.service;

import com.lpnu.MedicalClinic.exceptions.DoctorNotFoundException;
import com.lpnu.MedicalClinic.model.Doctor;
import com.lpnu.MedicalClinic.model.dto.DoctorRequestDTO;
import com.lpnu.MedicalClinic.model.dto.DoctorResponseDTO;
import com.lpnu.MedicalClinic.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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

    public DoctorResponseDTO createDoctor(DoctorRequestDTO doctorRequest) {
        Doctor doctor = new Doctor();
        doctor.setName(doctorRequest.getName());
        doctor.setSpecialization(doctorRequest.getSpecialization());
        doctor.setRating(doctorRequest.getRating());
        doctor.setSlots(new ArrayList<>());

        doctorRepository.save(doctor);

        return new DoctorResponseDTO(
                doctor.getName(),
                doctor.getSpecialization(),
                doctor.getRating(),
                doctor.getSlots());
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
