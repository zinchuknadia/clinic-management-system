package com.lpnu.MedicalClinic.service;

import com.lpnu.MedicalClinic.exceptions.DoctorNotFoundException;
import com.lpnu.MedicalClinic.model.Doctor;
import com.lpnu.MedicalClinic.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.getAllDoctors();
    }

    public Doctor getDoctorById(int id) {
        return doctorRepository.getDoctorById(id)
                .orElseThrow(() -> new DoctorNotFoundException("Doctor with id " + id + " does not exist"));
    }

    public Doctor createDoctor(Doctor doctor) {
        return doctorRepository.addDoctor(doctor);
    }

    public Doctor updateDoctor(int id, Doctor doctor) {
        Doctor updatedDoctor = getDoctorById(id);
        return doctorRepository.updateDoctor(id, doctor);
    }

    public void deleteDoctor(int id) {
        Doctor doctor = getDoctorById(id);
        doctorRepository.deleteDoctor(id);
    }
}
