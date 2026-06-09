package com.paynexa.account_service.kafka;

import com.paynexa.account_service.dto.UserRegisteredEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class UserRegistrationProducer {

    private static final Logger log = LoggerFactory.getLogger(UserRegistrationProducer.class);

    public void publish(UserRegisteredEvent event) {
        if (event != null) {
            log.info("User registered event published for userId: {}", event.getUserId());
        }
        // Kafka publishing will be added later
    }
}