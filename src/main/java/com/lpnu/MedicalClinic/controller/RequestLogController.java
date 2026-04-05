package com.lpnu.MedicalClinic.controller;

import com.lpnu.MedicalClinic.exceptions.RequestLogNotFoundException;
import com.lpnu.MedicalClinic.model.RequestLog;
import com.lpnu.MedicalClinic.model.dto.ErrorResponse;
import com.lpnu.MedicalClinic.service.RequestLogService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/request-logs")
@RequiredArgsConstructor
public class RequestLogController {
    private final RequestLogService requestLogService;

    @GetMapping
    public List<RequestLog> getRequestLogs() {
        return requestLogService.getAllRequestLogs();
    }

    @GetMapping("/{id}")
    public RequestLog getRequestLogById(@PathVariable Long id) {
        return requestLogService.getRequestLogById(id);
    }

    @PostMapping
    public ResponseEntity<RequestLog> createRequestLog(@RequestBody RequestLog requestLog) {
        RequestLog createdRequestLog = requestLogService.createRequestLog(requestLog);
        return new ResponseEntity<>(createdRequestLog, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RequestLog> updateRequestLog(@PathVariable Long id, @RequestBody RequestLog requestLog) {
        RequestLog updatedRequestLog = requestLogService.updateRequestLog(id, requestLog);
        return ResponseEntity.ok(updatedRequestLog);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRequestLog(@PathVariable Long id) {
        requestLogService.deleteRequestLog(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(RequestLogNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleException(RequestLogNotFoundException exception, HttpServletRequest request) {
        String path = request.getRequestURI();
        return new ErrorResponse("Not found", exception.getMessage(), path);
    }
}
