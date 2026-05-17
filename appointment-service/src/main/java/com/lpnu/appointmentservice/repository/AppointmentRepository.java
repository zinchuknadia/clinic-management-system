package com.lpnu.appointmentservice.repository;

import com.lpnu.appointmentservice.model.Appointment;
import com.lpnu.appointmentservice.model.AppointmentStatus;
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
            "(:patientId IS NULL OR a.patientId = :patientId) AND " +
            "(:status IS NULL OR a.status = :status) AND " +
            "(:doctorId IS NULL OR a.doctorId = :doctorId)")
    Page<Appointment> findByFilters(@Param("patientId") Long patientId,
                               @Param("doctorId") Long doctorId,
                               @Param("status") String status,
                               Pageable pageable);
}
