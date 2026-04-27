package com.lpnu.MedicalClinic.service;

import com.lpnu.MedicalClinic.exceptions.AppointmentLimitExceededException;
import com.lpnu.MedicalClinic.exceptions.AppointmentNotAvailableException;
import com.lpnu.MedicalClinic.model.*;
import com.lpnu.MedicalClinic.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import java.time.temporal.TemporalAccessor;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final ScheduleSlotRepository scheduleSlotRepository;
    private final AppointmentRepository appointmentRepository;

    private final DoctorService doctorService;
    private final PatientService patientService;
    private final ScheduleSlotService scheduleSlotService;
    private final AppointmentService appointmentService;

    @Transactional
    public Appointment bookAppointment(Long patientId, Long slotId) {
        Patient patient = patientService.getPatientById(patientId);
        ScheduleSlot slot = scheduleSlotService.getScheduleSlotById(slotId);

        checkAppointmentLimit(patientId);
        scheduleSlotService.reserve(slot);

        Appointment appointment = createAppointment(patient, slot);

        scheduleSlotRepository.save(slot);

        return appointment;
    }

    private void checkAppointmentLimit(Long patientId) {
        int appointmentLimit = 3;
        long activeAppointments = appointmentService.countByPatientIdAndStatus(patientId, AppointmentStatus.SCHEDULED);

        if (activeAppointments >= appointmentLimit) {
            throw new AppointmentLimitExceededException("Appointment limit exceeded");
        }
    }

    private Appointment createAppointment(Patient patient, ScheduleSlot slot) {
        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(slot.getDoctor());
        appointment.setSlot(slot);
        appointment.setStatus(AppointmentStatus.SCHEDULED);

        return appointmentService.createAppointment(appointment);
    }

    public Appointment cancelAppointment(Long appointmentId) {
        Appointment appointment = appointmentService.getAppointmentById(appointmentId);
        if (!appointment.getStatus().equals(AppointmentStatus.SCHEDULED)) {
            throw new AppointmentNotAvailableException("Appointment is not available");
        }
        appointment.setStatus(AppointmentStatus.CANCELLED);
        scheduleSlotService.free(appointment.getSlot());

        appointmentRepository.save(appointment);
        scheduleSlotRepository.save(appointment.getSlot());
        return appointment;
    }

    public List<ScheduleSlot> getAvailableSlots(Long doctorId) {
        Doctor doctor = doctorService.getDoctorById(doctorId);
        return doctor.getSlots().stream()
                .filter(ScheduleSlot::isAvailable)
                .filter(slot -> slot.getStartTime().isAfter(LocalDateTime.now()))
                .toList();
    }
}
