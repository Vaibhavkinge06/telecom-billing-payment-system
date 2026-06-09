package com.paynexa.log_lib.appender;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.AppenderBase;

public class KafkaLogAppender extends AppenderBase<ILoggingEvent> {

    @Override
    protected void append(ILoggingEvent eventObject) {

        System.out.println("LOG MESSAGE : "
                + eventObject.getFormattedMessage());

        System.out.println("LEVEL : "
                + eventObject.getLevel());

        System.out.println("LOGGER : "
                + eventObject.getLoggerName());
    }
}