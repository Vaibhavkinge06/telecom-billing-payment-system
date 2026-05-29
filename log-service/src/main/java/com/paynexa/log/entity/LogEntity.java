package com.paynexa.log.entity;


import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(indexName = "microservice-logs")
public class LogEntity {

    @Id
    private String id;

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
