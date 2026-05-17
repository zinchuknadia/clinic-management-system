package com.lpnu.MedicalClinic.repository;

import com.lpnu.MedicalClinic.model.Appointment;
import com.lpnu.MedicalClinic.model.AppointmentStatus;
import com.lpnu.MedicalClinic.model.Doctor;
import com.lpnu.MedicalClinic.model.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    long countByPatientIdAndStatus(Long patientId, AppointmentStatus status);

    @Query("SELECT a FROM Appointment a WHERE " +
            "(:patient IS NULL OR a.patient = :patient) AND " +
            "(:status IS NULL OR a.status = :status) AND " +
            "(:doctor IS NULL OR a.doctor = :doctor)")
    Page<Appointment> findByFilters(@Param("patient") Patient patient,
                               @Param("doctor") Doctor doctor,
                               @Param("status") String status,
                               Pageable pageable);
}
