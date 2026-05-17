package com.lpnu.appointmentservice.service;

import com.lpnu.appointmentservice.client.DoctorClient;
import com.lpnu.appointmentservice.client.PatientClient;
//import com.lpnu.appointmentservice.client.ScheduledSlotClient;
import com.lpnu.appointmentservice.exceptions.AppointmentLimitExceededException;
import com.lpnu.appointmentservice.exceptions.AppointmentNotAvailableException;
import com.lpnu.appointmentservice.model.*;
import com.lpnu.appointmentservice.model.dto.AppointmentRequestDTO;
import com.lpnu.appointmentservice.model.dto.AppointmentResponseDTO;
import com.lpnu.appointmentservice.model.dto.PatientDto;
import com.lpnu.appointmentservice.model.dto.ScheduleSlotDto;
import com.lpnu.appointmentservice.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final DoctorClient slotClient;
    private final AppointmentRepository appointmentRepository;

    private final DoctorClient doctorClient;
    private final PatientClient patientClient;
//    private final ScheduleSlotService scheduleSlotService;
    private final AppointmentService appointmentService;

    @Transactional
    public AppointmentResponseDTO bookAppointment(Long patientId, Long slotId) {
        PatientDto patient = patientClient.getPatient(patientId);
        ScheduleSlotDto slot = slotClient.getSlot(slotId);

        checkAppointmentLimit(patientId);
        slotClient.reserve(slot.getId());

        AppointmentResponseDTO appointment = createAppointment(patient, slot);

        slotClient.save(slot);

        return appointment;
    }

    private void checkAppointmentLimit(Long patientId) {
        int appointmentLimit = 3;
        long activeAppointments = appointmentService.countByPatientIdAndStatus(patientId, AppointmentStatus.SCHEDULED);

        if (activeAppointments >= appointmentLimit) {
            throw new AppointmentLimitExceededException("Appointment limit exceeded");
        }
    }

    private AppointmentResponseDTO createAppointment(PatientDto patient, ScheduleSlotDto slot) {
        AppointmentRequestDTO appointment = new AppointmentRequestDTO();
        appointment.setPatientId(patient.getId());
        appointment.setSlotId(slot.getId());

        return appointmentService.createAppointment(appointment);
    }

//    @Transactional
//    public Appointment cancelAppointment(Long appointmentId) {
//        AppointmentResponseDTO appointment = appointmentService.getAppointmentById(appointmentId);
//        if (!appointment.getStatus().equals(AppointmentStatus.SCHEDULED)) {
//            throw new AppointmentNotAvailableException("Appointment is not available");
//        }
//        appointment.setStatus(AppointmentStatus.CANCELLED);
//        scheduleSlotService.free(appointment.getSlot());
//
//        appointmentRepository.save(appointment);
//        scheduleSlotRepository.save(appointment.getSlot());
//        return appointment;
//    }

//    public List<ScheduleSlot> getAvailableSlots(Long doctorId) {
//        Doctor doctor = doctorService.getDoctorById(doctorId);
//        return doctor.getSlots().stream()
//                .filter(ScheduleSlot::isAvailable)
//                .filter(slot -> slot.getStartTime().isAfter(LocalDateTime.now()))
//                .toList();
//    }
}
