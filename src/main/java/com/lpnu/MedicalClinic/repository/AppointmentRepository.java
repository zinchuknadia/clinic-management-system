package com.lpnu.MedicalClinic.repository;

import com.lpnu.MedicalClinic.model.Appointment;
import com.lpnu.MedicalClinic.model.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    long countByPatientIdAndStatus(Long patientId, AppointmentStatus status);
}
