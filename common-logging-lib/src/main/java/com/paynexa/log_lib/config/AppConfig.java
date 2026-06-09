//package com.paynexa.log_lib.config;
//
//
//
//import com.paynexa.log_lib.aspect.LoggingAspect;
//import com.paynexa.log_lib.producer.KafkaLogProducer;
//import jakarta.servlet.http.HttpServletRequest;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.EnableAspectJAutoProxy;
//
//@Configuration
//@EnableAspectJAutoProxy
//public class AppConfig {
//
//    @Bean
//    public LoggingAspect loggingAspect(KafkaLogProducer kafkaLogProducer, HttpServletRequest request) {
//        return new LoggingAspect(kafkaLogProducer, request);
//    }
//}