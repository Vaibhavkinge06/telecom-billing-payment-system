package com.paynexa.log_lib.config;

import com.paynexa.log_lib.aspect.LoggingAspect;
import com.paynexa.log_lib.producer.KafkaLogProducer;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@RequiredArgsConstructor
@Configuration
public class LoggingAutoConfiguration {
    private final KafkaLogProducer logProducer;
    private final HttpServletRequest request;
    @Bean
    public LoggingAspect loggingAspect(
    ) {
        return new LoggingAspect(
                logProducer,
                request
        );
    }
}