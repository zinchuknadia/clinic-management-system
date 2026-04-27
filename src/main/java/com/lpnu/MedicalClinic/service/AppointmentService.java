package com.lpnu.MedicalClinic.service;

import com.lpnu.MedicalClinic.exceptions.AppointmentNotFoundException;
import com.lpnu.MedicalClinic.model.Appointment;
import com.lpnu.MedicalClinic.model.AppointmentStatus;
import com.lpnu.MedicalClinic.model.dto.AppointmentResponseDTO;
import com.lpnu.MedicalClinic.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new AppointmentNotFoundException("Appointment with id " + id + " does not exist"));
    }

    public Appointment createAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    public Appointment updateAppointment(Long id, Appointment appointment) {
        Appointment updatedAppointment = getAppointmentById(id);
        //TODO: update appointment fields
        return appointmentRepository.save(updatedAppointment);
    }

    public void deleteAppointment(Long id) {
        Appointment appointment = getAppointmentById(id);
        appointmentRepository.deleteById(id);
    }

    public long countByPatientIdAndStatus(Long patientId, AppointmentStatus appointmentStatus) {
        return appointmentRepository.countByPatientIdAndStatus(patientId, appointmentStatus);
    }

    public AppointmentResponseDTO toDTO(Appointment appointment) {
        AppointmentResponseDTO appointmentResponse = new AppointmentResponseDTO();
        appointmentResponse.setId(appointment.getId());
        appointmentResponse.setPatientId(appointment.getPatient().getId());
        appointmentResponse.setDoctorId(appointment.getDoctor().getId());
        appointmentResponse.setSlotId(appointment.getSlot().getId());
        appointmentResponse.setStatus(appointment.getStatus().toString());
        appointmentResponse.setCreatedAt(appointment.getCreatedAt());
        appointmentResponse.setUpdatedAt(appointment.getUpdatedAt());
        return appointmentResponse;
    }
}
