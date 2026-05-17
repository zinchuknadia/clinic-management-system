package com.lpnu.MedicalClinic.service;

import com.lpnu.MedicalClinic.exceptions.RequestLogNotFoundException;
import com.lpnu.MedicalClinic.model.RequestLog;
import com.lpnu.MedicalClinic.repository.RequestLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RequestLogService {
    private final RequestLogRepository requestLogRepository;

    public List<RequestLog> getAllRequestLogs() {
        return requestLogRepository.findAll();
    }

    public RequestLog getRequestLogById(Long id) {
        return requestLogRepository.findById(id)
                .orElseThrow(() -> new RequestLogNotFoundException("Request log with id " + id + " does not exist"));
    }

    public RequestLog createRequestLog(RequestLog requestLog) {
        return requestLogRepository.save(requestLog);
    }

    public RequestLog updateRequestLog(Long id, RequestLog requestLog) {
        RequestLog updatedRequestLog = getRequestLogById(id);
        //TODO: update request log fields
        return requestLogRepository.save(updatedRequestLog);
    }

    public void deleteRequestLog(Long id) {
        RequestLog requestLog = getRequestLogById(id);
        requestLogRepository.deleteById(id);
    }
}
