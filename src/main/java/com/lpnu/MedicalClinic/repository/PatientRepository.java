package com.lpnu.MedicalClinic.repository;

import com.lpnu.MedicalClinic.model.Patient;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class PatientRepository {
    private Map<Integer, Patient> patients = new HashMap<>();
    private int idCounter;

    public PatientRepository() {
        this.patients.put(1, new Patient("Marta", "Music", 17, "female", "0938572524", "music@gmail.com"));
        this.patients.put(2, new Patient("Maria", "Lysyk", 25, "female", "0938583523", "lysyk@gmail.com"));
        this.patients.put(3, new Patient("John", "Unloyal", 23, "male", "0638566358", "unloyal@gmail.com"));
        idCounter = 3;
    }

    public List<Patient> getAllPatients() {
        return new ArrayList<>(patients.values());
    }

    public Optional<Patient> getPatientById(int id) {
        return Optional.ofNullable(patients.get(id));
    }

    public Patient addPatient(Patient patient) {
        this.patients.put(++idCounter, patient);
        return patient;
    }

    public Patient updatePatient(int id, Patient patient) {
        this.patients.replace(id, patient);
        return patients.get(id);
    }

    public void deletePatient(int id) {
        patients.remove(id);
    }
}
