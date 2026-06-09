package com.paynexa.log_lib.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class LogEvent {
    private String serviceName;
    private String traceId;
    private String correlationId;
    private String level;
    private String message;
    private String endpoint;
    private Long responseTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;
}