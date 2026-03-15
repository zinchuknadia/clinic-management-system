package com.lpnu.MedicalClinic.repository;

import com.lpnu.MedicalClinic.model.Doctor;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class DoctorRepository {
    private Map<Integer, Doctor> doctors = new HashMap<>();
    private int idCounter;

    public DoctorRepository() {
        this.doctors.put(1, new Doctor("Nika", "Ripova", "ripova@gmail.com", "0638568358", "psychologist", "psychiatry", 6));
        this.doctors.put(2, new Doctor("Amanda", "Zibrova", "zibrova@gmail.com", "0668568348", "psychologist", "emergency", 6));
        this.doctors.put(3, new Doctor("Lucy", "Anaconda", "anaconda@gmail.com", "0678568355", "physician", "rehabilitation", 6));
        idCounter = 3;
    }

    public List<Doctor> getAllDoctors() {
        return new ArrayList<>(doctors.values());
    }

    public Optional<Doctor> getDoctorById(int id) {
        return Optional.ofNullable(doctors.get(id));
    }

    public Doctor addDoctor(Doctor doctor) {
        this.doctors.put(++idCounter, doctor);
        return doctor;
    }

    public Doctor updateDoctor(int id, Doctor doctor) {
        this.doctors.replace(id, doctor);
        return doctors.get(id);
    }

    public void deleteDoctor(int id) {
        this.doctors.remove(id);
    }
}
