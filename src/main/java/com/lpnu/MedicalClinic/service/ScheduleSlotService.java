package com.lpnu.MedicalClinic.service;

import com.lpnu.MedicalClinic.exceptions.ScheduleSlotNotFoundException;
import com.lpnu.MedicalClinic.model.ScheduleSlot;
import com.lpnu.MedicalClinic.repository.ScheduleSlotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleSlotService {
    private final ScheduleSlotRepository scheduleSlotRepository;

    public List<ScheduleSlot> getAllScheduleSlots() {
        return scheduleSlotRepository.findAll();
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
}
