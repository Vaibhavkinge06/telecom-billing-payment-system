package com.paynexa.user_service.controller;



import com.paynexa.log_lib.producer.KafkaLogProducer;
import com.paynexa.log_lib.util.TraceUtil;
import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@Slf4j
@RestController
@RequestMapping("${api-url}")
@RequiredArgsConstructor
public class UserController {
    private final KafkaLogProducer kafkaLogProducer;


    @GetMapping
    public String getServer() {
        System.out.println("User--->Controller");
//        LogEvent event = LogEvent.builder().traceId(TraceUtil.generateTraceId()).serviceName("user-service").level("ERROR").message("User API called").endpoint("/api/v1/users").timestamp(LocalDateTime.now()).build();
//        kafkaLogProducer.publish(event);
//
//        log.info("this massage from user service and aftr compleate AOP logging....");

        return "hello from User-service";
    }

}
