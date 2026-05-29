package com.paynexa.log_lib.util;



import java.util.UUID;

public class TraceUtil {

    public static String generateTraceId() {

        return UUID.randomUUID().toString();
    }
}
