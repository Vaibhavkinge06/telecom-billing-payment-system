package com.paynexa.log.consumer;


import com.paynexa.log_lib.dto.LogEvent;
import com.paynexa.log.processor.LogProcessor;
import com.paynexa.log.services.LogService;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class LogConsumer {

    private final LogService loggingService;

    private final LogProcessor logProcessor;

    @KafkaListener(topics = "logs-topic", groupId = "logging-group")
    public void consume(LogEvent event) {
        System.out.println("consumer"+event.toString());
        log.info("Received log from: {}", event.getServiceName());

        LogEvent processedEvent = logProcessor.process(event);

        loggingService.save(processedEvent);
    }

}
