package com.paynexa.log_lib.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LogEvent {
    private String serviceName;
    private String traceId;
    private String correlationId;
    private String level;
    private String message;
    private String endpoint;
    private Long responseTime;
    private LocalDateTime timestamp;
}