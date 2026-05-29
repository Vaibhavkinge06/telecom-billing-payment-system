package com.paynexa.log.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data
public class LogEvent {
    private String serviceName;

    private String traceId;

    private String correlationId;

    private String level;

    private String message;

    private String exception;

    private String endpoint;

    private String httpMethod;

    private Long responseTime;

    private LocalDateTime timestamp;
}
