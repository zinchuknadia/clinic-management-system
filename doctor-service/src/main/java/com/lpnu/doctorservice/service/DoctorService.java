package com.lpnu.doctorservice.service;

import com.lpnu.doctorservice.exceptions.DoctorNotFoundException;
import com.lpnu.doctorservice.model.Doctor;
import com.lpnu.doctorservice.model.dto.DoctorRequestDTO;
import com.lpnu.doctorservice.model.dto.DoctorResponseDTO;
import com.lpnu.doctorservice.model.dto.ScheduleSlotResponseDTO;
import com.lpnu.doctorservice.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepository doctorRepository;

    public Page<Doctor> getAllDoctors(String spec, Double rating, Pageable pageable) {
        return doctorRepository.findByFilters(spec, rating, pageable);
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new DoctorNotFoundException("Doctor with id " + id + " does not exist"));
    }

    public Doctor createDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public Doctor updateDoctor(Long id, Doctor doctor) {
        Doctor updatedDoctor = getDoctorById(id);
        //TODO: update doctor fields
        return doctorRepository.save(updatedDoctor);
    }

    public void deleteDoctor(Long id) {
        Doctor doctor = getDoctorById(id);
        doctorRepository.deleteById(id);
    }

    public Doctor toEntity(DoctorRequestDTO doctorRequestDTO) {
        Doctor doctor = new Doctor();
        doctor.setName(doctorRequestDTO.getName());
        doctor.setSpecialization(doctorRequestDTO.getSpecialization());
        doctor.setRating(doctorRequestDTO.getRating());
        doctor.setSlots(new ArrayList<>());

        return doctor;
    }

    public DoctorResponseDTO toDTO(Doctor doctor) {
        DoctorResponseDTO doctorResponseDTO = new DoctorResponseDTO();
        doctorResponseDTO.setId(doctor.getId());
        doctorResponseDTO.setName(doctor.getName());
        doctorResponseDTO.setSpecialization(doctor.getSpecialization());
        doctorResponseDTO.setRating(doctor.getRating());

        List<ScheduleSlotResponseDTO> slots = doctor.getSlots().stream()
                .map(scheduleSlot -> {
                    return new ScheduleSlotResponseDTO(
                            scheduleSlot.getId(),
                            scheduleSlot.getDoctor().getId(),
                            scheduleSlot.getStartTime(),
                            scheduleSlot.getEndTime(),
                            scheduleSlot.isAvailable()
                    );
                })
                .toList();
        doctorResponseDTO.setSlots(slots);

        return doctorResponseDTO;
    }
}
