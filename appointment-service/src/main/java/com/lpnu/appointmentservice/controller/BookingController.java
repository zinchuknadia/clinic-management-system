package com.lpnu.appointmentservice.controller;

//import com.lpnu.appointmentservice.client.ScheduledSlotClient;
import com.lpnu.appointmentservice.exceptions.AppointmentLimitExceededException;
import com.lpnu.appointmentservice.model.dto.AppointmentRequestDTO;
import com.lpnu.appointmentservice.model.dto.AppointmentResponseDTO;
import com.lpnu.appointmentservice.model.dto.ErrorResponse;
import com.lpnu.appointmentservice.service.AppointmentService;
import com.lpnu.appointmentservice.service.BookingService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;
//    private final AppointmentService appointmentService;
//    private final ScheduledSlotClient slotClient;

    @PostMapping("/book")
    public ResponseEntity<AppointmentResponseDTO> bookAppointment(@RequestBody AppointmentRequestDTO appointmentRequest) {
        AppointmentResponseDTO appointment = bookingService.bookAppointment(
                appointmentRequest.getPatientId(),
                appointmentRequest.getSlotId());
        return ResponseEntity.ok(appointment);
    }

//    @PostMapping("/cancel")
//    public ResponseEntity<AppointmentResponseDTO> cancelAppointment(@RequestParam Long appointmentId) {
//        Appointment appointment = bookingService.cancelAppointment(appointmentId);
//        return ResponseEntity.ok(appointmentService.toDTO(appointment));
//    }

//    @GetMapping("/available-slots/{doctorId}")
//    public List<ScheduleSlotResponseDTO> getAvailableSlots(@PathVariable Long doctorId) {
//        List<ScheduleSlot> availableSlots = bookingService.getAvailableSlots(doctorId);
//        return availableSlots.stream().map(scheduleSlotService::toDTO).toList();
//    }

    @ExceptionHandler(AppointmentLimitExceededException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleException(AppointmentLimitExceededException exception, HttpServletRequest request) {
        String path = request.getRequestURI();
        return new ErrorResponse("Bad request", exception.getMessage(), path);
    }
}
