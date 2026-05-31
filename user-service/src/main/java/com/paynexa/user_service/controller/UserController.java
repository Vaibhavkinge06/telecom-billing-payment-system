package com.paynexa.user_service.controller;

import com.paynexa.log_lib.dto.LogEvent;
import com.paynexa.log_lib.producer.KafkaLogProducer;
import com.paynexa.log_lib.util.TraceUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("${api-url}")
@RequiredArgsConstructor
public class UserController {
    private final KafkaLogProducer kafkaLogProducer;

    @GetMapping
    public String getServer() {
        System.out.println("User--->Controller");
        LogEvent event = LogEvent.builder().traceId(TraceUtil.generateTraceId()).serviceName("user-service").level("ERROR").message("User API called").endpoint("/api/v1/users").timestamp(LocalDateTime.now()).build();
        kafkaLogProducer.publish(event);
        return "hello from User-service";
    }

    @GetMapping("/{value}/{msg}")
    public String getError(@PathVariable String value,@PathVariable String msg) {
        System.out.println("User--->Controller");
        LogEvent event = LogEvent.builder().traceId(TraceUtil.generateTraceId()).serviceName("user-service").level(value).message(msg).endpoint("/api/v1/users").timestamp(LocalDateTime.now()).build();
        kafkaLogProducer.publish(event);
        return "hello from User-service";
    }

}
