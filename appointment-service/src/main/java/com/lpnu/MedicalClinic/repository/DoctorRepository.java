package com.lpnu.MedicalClinic.repository;

import com.lpnu.MedicalClinic.model.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    @Query("SELECT d FROM Doctor d WHERE " +
            "(:specialization IS NULL OR d.specialization = :specialization) AND " +
            "(:rating IS NULL OR d.rating = :rating)")
    Page<Doctor> findByFilters(@Param("specialization") String specialization,
                               @Param("rating") Double rating,
                               Pageable pageable);
}
