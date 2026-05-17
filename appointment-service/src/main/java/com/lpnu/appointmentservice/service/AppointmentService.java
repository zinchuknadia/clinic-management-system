package com.lpnu.appointmentservice.service;

import com.lpnu.appointmentservice.client.DoctorClient;
import com.lpnu.appointmentservice.client.PatientClient;
//import com.lpnu.appointmentservice.client.ScheduledSlotClient;
import com.lpnu.appointmentservice.exceptions.AppointmentNotFoundException;
import com.lpnu.appointmentservice.model.Appointment;
import com.lpnu.appointmentservice.model.AppointmentStatus;
import com.lpnu.appointmentservice.model.dto.*;
import com.lpnu.appointmentservice.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorClient doctorClient;
    private final PatientClient patientClient;
//    private final ScheduledSlotClient slotClient;

    public Page<AppointmentResponseDTO> getAllAppointments(Long patientId, Long doctorId, AppointmentStatus status, Pageable pageable) {
        PatientDto patient = patientClient.getPatient(patientId);
        DoctorDto doctor = doctorClient.getDoctor(doctorId);
        Page<Appointment> appointments = appointmentRepository.findByFilters(patient.getId(), doctor.getId(), status.toString(), pageable);
        return appointments.map(this::toDTO);
    }

    public AppointmentResponseDTO getAppointmentById(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new AppointmentNotFoundException("Appointment with id " + id + " does not exist"));
        return toDTO(appointment);
    }

    public AppointmentResponseDTO createAppointment(AppointmentRequestDTO appointmentRequest) {
        Appointment appointment = toEntity(appointmentRequest);
        appointmentRepository.save(appointment);
        return toDTO(appointment);
    }
//
//    public Appointment updateAppointment(Long id, Appointment appointment) {
//        AppointmentResponseDTO updatedAppointment = getAppointmentById(id);
//        //TODO: update appointment fields
//        return appointmentRepository.save(updatedAppointment);
//    }

    public void deleteAppointment(Long id) {
        AppointmentResponseDTO appointment = getAppointmentById(id);
        appointmentRepository.deleteById(id);
    }

    public long countByPatientIdAndStatus(Long patientId, AppointmentStatus appointmentStatus) {
        return appointmentRepository.countByPatientIdAndStatus(patientId, appointmentStatus);
    }

    private Appointment toEntity(AppointmentRequestDTO appointmentRequestDTO) {
        ScheduleSlotDto slot = doctorClient.getSlot(appointmentRequestDTO.getSlotId());

        Appointment appointment = new Appointment();
        appointment.setPatientId(appointmentRequestDTO.getPatientId());
        appointment.setDoctorId(slot.getDoctorId());
        appointment.setSlotId(appointmentRequestDTO.getSlotId());
        appointment.setStatus(AppointmentStatus.SCHEDULED);

        return appointment;
    }

    public AppointmentResponseDTO toDTO(Appointment appointment) {
        AppointmentResponseDTO appointmentResponse = new AppointmentResponseDTO();
        appointmentResponse.setId(appointment.getId());
        appointmentResponse.setPatientId(appointment.getPatientId());
        appointmentResponse.setDoctorId(appointment.getDoctorId());
        appointmentResponse.setSlotId(appointment.getSlotId());
        appointmentResponse.setStatus(appointment.getStatus().toString());
        appointmentResponse.setCreatedAt(appointment.getCreatedAt());
        appointmentResponse.setUpdatedAt(appointment.getUpdatedAt());
        return appointmentResponse;
    }
}
