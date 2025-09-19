package com.learning.kafka.consumer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaConsumerService {

    @KafkaListener(topics = "${app.kafka.topic}", groupId = "demo-group")
    public void consumer1(String message) throws InterruptedException {
        Thread.sleep(100);
        //logMessage("Consumed message by consumer 1: " + message);
    }

    @KafkaListener(topics = "${app.kafka.topic}", groupId = "demo-group")
    public void consumer2(String message) throws InterruptedException {
        Thread.sleep(100);
        //logMessage("Consumed message by consumer 2: " + message);
    }

    @KafkaListener(
            topics = "${app.kafka.topic}",
            groupId = "demo-group",
            concurrency = "3" // up to number of partitions
    )
    public void consume(String message) throws InterruptedException {
        Thread.sleep(100);
       log.info("✅ Consumed message by thread : {}: {}", Thread.currentThread().getName(), message);
    }

    private void logMessage(String message) {
       // log.info(message);
    }

}
