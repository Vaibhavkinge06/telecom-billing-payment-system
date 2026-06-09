package com.paynexa.log_lib.producer;

import com.paynexa.log_lib.dto.LogEvent;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

//@Component
@RequiredArgsConstructor
public class KafkaLogProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publish(LogEvent event) {
        System.out.println("Using annotations---->"+event.toString());
        kafkaTemplate.send("logs-topic", event);
    }
}

