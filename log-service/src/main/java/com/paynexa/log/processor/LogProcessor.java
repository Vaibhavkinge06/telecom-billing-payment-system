package com.paynexa.log.processor;


import com.paynexa.log_lib.dto.LogEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class LogProcessor {

    public LogEvent process(LogEvent event) {

        if (event.getMessage() != null) {

            event.setMessage(
                    event.getMessage()
                            .replaceAll("(?i)password=.*?()", "password=****")
            );
        }

        return event;
    }
}