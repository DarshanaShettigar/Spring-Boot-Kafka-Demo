package com.example.SpringBootKafkaTask2.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "order.created", groupId = "my_group_id")
    public void receiveOrder(String message) {
        System.out.println("Receive order: " + message);
    }
}
