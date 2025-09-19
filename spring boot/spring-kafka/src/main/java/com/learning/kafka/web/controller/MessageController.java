package com.learning.kafka.web.controller;

import com.learning.kafka.admin.KafkaAdminService;
import com.learning.kafka.producer.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.admin.TopicListing;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/kafka")
@RequiredArgsConstructor
public class MessageController {

    private final KafkaProducerService producerService;
    private final KafkaAdminService adminService;

    @Value("${app.kafka.topic}")
    private String topicName;

    @PostMapping("/publish")
    public String publishMessage(@RequestParam String message) {
        producerService.sendMessage(topicName, message);
        return "Message sent: " + message;
    }

    @GetMapping("/topics")
    public Collection<TopicListing> listTopics() throws ExecutionException, InterruptedException {
        return adminService.listTopics();
    }
}

