package com.andy.springdemo.service.impl;

import org.springframework.stereotype.Component;

@Component
public class KafkaConsumerService {
    public void receiveMessage(String message) {
        System.out.println("Received message: " + message);
    }
}
