package com.lpnu.MedicalClinic.service;

import com.lpnu.MedicalClinic.exceptions.AppointmentNotFoundException;
import com.lpnu.MedicalClinic.model.Appointment;
import com.lpnu.MedicalClinic.repository.AppointmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.getAllAppointments();
    }

    public Appointment getAppointmentById(int id) {
        return appointmentRepository.getAppointmentById(id)
                .orElseThrow(() -> new AppointmentNotFoundException("Appointment with id " + id + " does not exist"));
    }

    public Appointment createAppointment(Appointment appointment) {
        return appointmentRepository.addAppointment(appointment);
    }

    public Appointment updateAppointment(int id, Appointment appointment) {
        Appointment updatedAppointment = getAppointmentById(id);
        return appointmentRepository.updateAppointment(id, appointment);
    }

    public void deleteAppointment(int id) {
        Appointment appointment = getAppointmentById(id);
        appointmentRepository.deleteAppointment(id);
    }
}
