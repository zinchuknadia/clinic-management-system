package com.lpnu.MedicalClinic.repository;

import com.lpnu.MedicalClinic.model.Appointment;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.*;

@Repository
public class AppointmentRepository {
    private Map<Integer, Appointment> appointments = new HashMap<>();
    private int idCounter;

    public AppointmentRepository() {
        this.appointments.put(1, new Appointment(1, 1, 1, 2, 3, LocalDateTime.of(2022, 12, 1, 13, 0), "status", "reason", "201c", "note"));
        this.appointments.put(2, new Appointment(2, 1, 3, 3, 2, LocalDateTime.of(2023, 8, 12, 10, 40), "status", "reason", "205c", "note"));
        this.appointments.put(3, new Appointment(3, 3, 2, 1, 1, LocalDateTime.of(2021, 1, 5, 18, 20), "status", "reason", "201d", "note"));
        idCounter = 3;
    }

    public List<Appointment> getAllAppointments() {
        return new ArrayList<>(appointments.values());
    }

    public Optional<Appointment> getAppointmentById(int id) {
        return Optional.ofNullable(appointments.get(id));
    }

    public Appointment addAppointment(Appointment appointment) {
        this.appointments.put(++idCounter, appointment);
        return appointment;
    }

    public Appointment updateAppointment(int id, Appointment appointment) {
        this.appointments.replace(id, appointment);
        return appointments.get(id);
    }

    public void deleteAppointment(int id) {
        this.appointments.remove(id);
    }
}
