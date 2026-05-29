package com.paynexa.log.services;

import com.paynexa.log.dto.LogEvent;
import com.paynexa.log.entity.LogEntity;
import com.paynexa.log.repository.LogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LogService {


    private final LogRepository logRepository;

    public void save(LogEvent
                             event) {

        LogEntity document = LogEntity.builder()
                .serviceName(event.getServiceName())
                .traceId(event.getTraceId())
                .correlationId(event.getCorrelationId())
                .level(event.getLevel())
                .message(event.getMessage())
                .exception(event.getException())
                .endpoint(event.getEndpoint())
                .httpMethod(event.getHttpMethod())
                .responseTime(event.getResponseTime())
                .timestamp(event.getTimestamp())
                .build();

        logRepository.save(document);
    }
}
