package com.learning.kafka.producer;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${app.kafka.topic}")
    private String topicName;

    public void sendMessage(String topic, String message) {
        System.out.println("\n\n\n\n");
        kafkaTemplate.send(topic, message)
                .thenAccept(result -> {
                    if (result != null) {
                        log.info("✅ Message [{}] delivered to topic-partition [{}-{}] @ offset {}",
                                message,
                                result.getRecordMetadata().topic(),
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset());
                    }
                });
        System.out.println("\n\n\n\n");
        // log.info("✅ Sent message: {} to topic: {}", message, topic);
    }

    // Scheduler that pushes a message every 1 second
    @Scheduled(fixedRate = 10000, initialDelay = 20000) // 1000 ms = 1 sec
    public void pushMessageEverySecond() {
        String message = "Hello Kafka " + System.currentTimeMillis();
        sendMessage(topicName, message);
    }

    @PostConstruct
    public void printProducerConfig() {
        Map<String, Object> config = kafkaTemplate.getProducerFactory().getConfigurationProperties();
        log.info("Producer Config: {}", config);
    }

}
