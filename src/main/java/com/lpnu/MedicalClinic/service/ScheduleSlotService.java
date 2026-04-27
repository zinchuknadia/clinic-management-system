package com.lpnu.MedicalClinic.service;

import com.lpnu.MedicalClinic.exceptions.ScheduleSlotNotFoundException;
import com.lpnu.MedicalClinic.exceptions.SlotAlreadyBookedException;
import com.lpnu.MedicalClinic.model.Doctor;
import com.lpnu.MedicalClinic.model.ScheduleSlot;
import com.lpnu.MedicalClinic.model.dto.ScheduleSlotRequestDTO;
import com.lpnu.MedicalClinic.model.dto.ScheduleSlotResponseDTO;
import com.lpnu.MedicalClinic.repository.ScheduleSlotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ScheduleSlotService {
    private final ScheduleSlotRepository scheduleSlotRepository;
    private final DoctorService doctorService;

    public Page<ScheduleSlot> getAllScheduleSlots(Long doctorId, boolean isAvailable, Pageable pageable) {
        Doctor doctor = doctorService.getDoctorById(doctorId);
        return scheduleSlotRepository.findByFilters(doctor, isAvailable, pageable);
    }

    public ScheduleSlot getScheduleSlotById(Long id) {
        return scheduleSlotRepository.findById(id)
                .orElseThrow(() -> new ScheduleSlotNotFoundException("Schedule slot with id " + id + " does not exist"));
    }

    public ScheduleSlot createScheduleSlot(ScheduleSlot scheduleSlot) {
        return scheduleSlotRepository.save(scheduleSlot);
    }

    public ScheduleSlot updateScheduleSlot(Long id, ScheduleSlot scheduleSlot) {
        ScheduleSlot updatedScheduleSlot = getScheduleSlotById(id);
        //TODO: update schedule slot fields
        return scheduleSlotRepository.save(updatedScheduleSlot);
    }

    public void deleteScheduleSlot(Long id) {
        ScheduleSlot scheduleSlot = getScheduleSlotById(id);
        scheduleSlotRepository.deleteById(id);
    }

    public void reserve(ScheduleSlot slot) {
        if (!slot.isAvailable()) {
            throw new SlotAlreadyBookedException("Slot is already booked");
        }
        slot.setAvailable(false);
    }

    public void free(ScheduleSlot slot) {
        slot.setAvailable(true);
    }

    public ScheduleSlot toEntity(ScheduleSlotRequestDTO scheduleSlotRequest) {
        Doctor doctor = doctorService.getDoctorById(scheduleSlotRequest.getDoctorId());

        ScheduleSlot scheduleSlot = new ScheduleSlot();
        scheduleSlot.setDoctor(doctor);
        scheduleSlot.setStartTime(scheduleSlotRequest.getStartTime());
        scheduleSlot.setEndTime(scheduleSlotRequest.getEndTime());
        scheduleSlot.setAvailable(true);

        return scheduleSlot;
    }

    public ScheduleSlotResponseDTO toDTO(ScheduleSlot scheduleSlot) {
        ScheduleSlotResponseDTO responseDTO = new ScheduleSlotResponseDTO();
        responseDTO.setId(scheduleSlot.getId());
        responseDTO.setDoctorId(scheduleSlot.getDoctor().getId());
        responseDTO.setStartTime(scheduleSlot.getStartTime());
        responseDTO.setEndTime(scheduleSlot.getEndTime());
        responseDTO.setAvailable(scheduleSlot.isAvailable());
        return responseDTO;
    }
}
