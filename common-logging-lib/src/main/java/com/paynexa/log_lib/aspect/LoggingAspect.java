package com.paynexa.log_lib.aspect;

import com.paynexa.log_lib.annotation.LogExecution;
import com.paynexa.log_lib.dto.LogEvent;

import com.paynexa.log_lib.producer.KafkaLogProducer;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

//@Component
@Aspect
@RequiredArgsConstructor
public class LoggingAspect {

    private final KafkaLogProducer logProducer;
    private final HttpServletRequest request;

    @Value("${spring.application.name}")
    private String serviceName;

    @Around("@annotation(logExecution)")
    public Object logMethodExecution(
            ProceedingJoinPoint joinPoint,
            LogExecution logExecution
    ) throws Throwable {

        long startTime = System.currentTimeMillis();

        try {

            Object result = joinPoint.proceed();

            long responseTime =
                    System.currentTimeMillis() - startTime;

            LogEvent event = LogEvent.builder()
                    .serviceName(serviceName)
                    .traceId(MDC.get("traceId"))
                    .correlationId(MDC.get("correlationId"))
                    .level("INFO")
                    .message("Method executed successfully")
                    .endpoint(request.getRequestURI())
                    .responseTime(responseTime)
                    .timestamp(LocalDateTime.now())
                    .build();

            logProducer.publish(event);

            return result;

        } catch (Exception ex) {

            long responseTime =
                    System.currentTimeMillis() - startTime;

            LogEvent event = LogEvent.builder()
                    .serviceName(serviceName)
                    .traceId(MDC.get("traceId"))
                    .correlationId(MDC.get("correlationId"))
                    .level("ERROR")
                    .message(ex.getMessage())
                    .endpoint(request.getRequestURI())
                    .responseTime(responseTime)
                    .timestamp(LocalDateTime.now())
                    .build();
            System.out.println(event.toString());
            logProducer.publish(event);

            throw ex;
        }
    }
}