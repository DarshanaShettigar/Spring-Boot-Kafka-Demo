package com.example.SpringBootKafkaTask2.controller;

import com.example.SpringBootKafkaTask2.service.KafkaProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class KafkaController {
    private final KafkaProducerService kafkaProducerService;
    @Autowired
    public KafkaController(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    @PostMapping("/sendorder")
    public void sendOrderToTopic(@RequestParam("message") String message) {
        kafkaProducerService.sendOrder(message);
    }
}
