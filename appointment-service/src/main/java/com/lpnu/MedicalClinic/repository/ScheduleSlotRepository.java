package com.lpnu.MedicalClinic.repository;

import com.lpnu.MedicalClinic.model.Doctor;
import com.lpnu.MedicalClinic.model.ScheduleSlot;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ScheduleSlotRepository extends JpaRepository<ScheduleSlot, Long> {
    @Query("SELECT s FROM ScheduleSlot s WHERE " +
            "(:doctor IS NULL OR s.doctor = :doctor) AND " +
            "(:isAvailable IS NULL OR s.isAvailable = :isAvailable)")
    Page<ScheduleSlot> findByFilters(@Param("doctor") Doctor doctor,
                               @Param("isAvailable") boolean isAvailable,
                               Pageable pageable);
}
