 # Spring Kafka Learning Project — Spring Boot 3 + Apache Kafka Demo

## What is kafka?
Apache Kafka is an open-source distributed event streaming platform used for building real-time data pipelines and streaming applications.
It was originally developed at LinkedIn and later open-sourced, now maintained by the Apache Software Foundation.

# Why Kafka?

## 🚀 Key Benefits
- **High Throughput & Low Latency** → Handles millions of messages per second.  
- **Scalable** → Can scale brokers, partitions, and consumers independently.  
- **Durable & Fault Tolerant** → Replication ensures data is not lost.  
- **Decoupled Systems** → Producers and consumers are independent, enabling event-driven microservices.  

## 🔧 Common Use Cases
- **Real-time analytics** (clickstreams, IoT sensors)  
- **Data pipelines** (ETL, streaming to data lakes)  
- **Log aggregation & monitoring**  
- **Event-driven microservices**  

# Kafka vs RabbitMQ / ActiveMQ

| Feature             | **Kafka**                                                                 | **RabbitMQ / ActiveMQ (Traditional MQs)**                     |
|---------------------|---------------------------------------------------------------------------|---------------------------------------------------------------|
| **Messaging Model** | Publish–Subscribe with log storage                                        | Queue (point-to-point) & Publish–Subscribe                    |
| **Message Retention** | Messages retained for a configurable time/size, even after consumption | Messages removed once consumed                                |
| **Replayability**   | Consumers can re-read messages by resetting offset                        | Not possible (message gone after consumption)                 |
| **Throughput**      | Very high (millions of msgs/sec)                                          | Moderate (thousands to hundreds of thousands msgs/sec)        |
| **Latency**         | Low latency but optimized for throughput                                  | Very low latency, optimized for delivery guarantees           |
| **Persistence**     | Always persisted to disk and replicated across brokers                    | In-memory by default; persistence is optional                 |
| **Scalability**     | Horizontally scalable using partitions & brokers                          | Limited scaling, clustering is more complex                   |
| **Fault Tolerance** | High – replication across brokers ensures durability                      | Medium – some support for clustering/replication but less robust |
| **Delivery Semantics** | At least once (default), at most once, exactly once (with config)      | At least once, at most once                                   |
| **Consumer Groups** | Multiple consumer groups can read the same data independently             | One consumer removes a message; broadcast via pub-sub possible |
| **Best Suited For** | Event-driven architectures, real-time analytics, log aggregation, streaming pipelines | Transactional systems, job/task queues, request–response messaging |
| **Analogy**         | Like a **library** – events stored, multiple readers at different times   | Like a **postal service** – once delivered, message is gone   |

---

## 👉 Rule of Thumb
- **Use RabbitMQ/ActiveMQ** → When you need *simple, reliable message delivery* (job queues, RPC).  
- **Use Kafka** → When you need *scalable, durable, replayable event streams* (real-time analytics, microservices).  


# Key Concepts

## Event Streaming
Kafka is designed for handling streams of records/events (like logs, metrics, financial transactions, orders, etc.) in real time.

## Distributed
- Kafka runs as a cluster of servers (**brokers**), scalable across multiple machines.  
- It provides fault tolerance by replicating data across brokers.

## Pub/Sub Messaging
Kafka works as a **publish-subscribe system**:
- **Producers** publish data (events) to topics.  
- **Consumers** subscribe and read those events.

## Topics & Partitions
- Data in Kafka is organized into **topics**.  
- Each topic is split into **partitions**, which allow Kafka to scale horizontally and process high throughput.

## Retention
- Unlike traditional message queues, Kafka stores events for a configurable **retention period** (time- or size-based), even after they are consumed.

# Kafka’s Core Components

- **Producer** → Sends events to Kafka topics.  
- **Broker** → Kafka server that stores and serves data.  
- **Consumer** → Reads events from Kafka topics.  
- **Zookeeper / KRaft** → Manages metadata and cluster coordination  
  - **Zookeeper** in older versions  
  - **KRaft** in newer versions (ZooKeeper removal initiative)  


# Kafka Setup on local
    Here, I used docker but we can use binary or zip to run kafka on local system

## [Minimal single-broker setup (local dev)](./docker-compose/docker-compose.yaml)
```yaml
services:
  zookeeper:
    image: confluentinc/cp-zookeeper:7.6.0
    container_name: zookeeper
    ports:
      - "2181:2181"
    environment:
      ZOOKEEPER_CLIENT_PORT: 2181
      ZOOKEEPER_TICK_TIME: 2000

  kafka:
    image: confluentinc/cp-kafka:7.6.0
    container_name: kafka
    ports:
      - "9092:9092"
    environment:
      KAFKA_BROKER_ID: 1
      KAFKA_ZOOKEEPER_CONNECT: zookeeper:2181
      KAFKA_ADVERTISED_LISTENERS: PLAINTEXT://localhost:9092
      KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR: 1
    depends_on:
      - zookeeper

```
## [Multi-broker cluster setup (production-like)](./docker-compose/docker-compose-multi-node.yaml)
```yaml
version: '3.8'

services:
  zookeeper:
    image: confluentinc/cp-zookeeper:7.6.0
    ports:
      - "2181:2181"
    environment:
      ZOOKEEPER_CLIENT_PORT: 2181
      ZOOKEEPER_TICK_TIME: 2000

  kafka1:
    image: confluentinc/cp-kafka:7.6.0
    ports:
      - "9092:9092"
    environment:
      KAFKA_BROKER_ID: 1
      KAFKA_ZOOKEEPER_CONNECT: zookeeper:2181
      KAFKA_ADVERTISED_LISTENERS: PLAINTEXT://localhost:9092
      KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR: 3
    depends_on:
      - zookeeper

  kafka2:
    image: confluentinc/cp-kafka:7.6.0
    ports:
      - "9093:9093"
    environment:
      KAFKA_BROKER_ID: 2
      KAFKA_ZOOKEEPER_CONNECT: zookeeper:2181
      KAFKA_ADVERTISED_LISTENERS: PLAINTEXT://localhost:9093
      KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR: 3
    depends_on:
      - zookeeper

  kafka3:
    image: confluentinc/cp-kafka:7.6.0
    ports:
      - "9094:9094"
    environment:
      KAFKA_BROKER_ID: 3
      KAFKA_ZOOKEEPER_CONNECT: zookeeper:2181
      KAFKA_ADVERTISED_LISTENERS: PLAINTEXT://localhost:9094
      KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR: 3
    depends_on:
      - zookeeper

```
## [With ZooKeeper vs With KRaft mode](./docker-compose/docker-compose-kraft.yaml)
```yaml
services:
  kafka:
    image: confluentinc/cp-kafka:7.6.0
    container_name: kafka-kraft
    ports:
      - "9092:9092"
    environment:
      KAFKA_PROCESS_ROLES: broker,controller
      KAFKA_NODE_ID: 1
      KAFKA_LISTENERS: PLAINTEXT://:9092,CONTROLLER://:9093
      KAFKA_ADVERTISED_LISTENERS: PLAINTEXT://localhost:9092
      KAFKA_CONTROLLER_QUORUM_VOTERS: 1@localhost:9093
      KAFKA_CONTROLLER_LISTENER_NAMES: CONTROLLER
      KAFKA_LOG_DIRS: /tmp/kraft-combined-logs

```

# Create First Producer/Consumer
- [Example and Explanation](./Kafka%20Example.md)

## Dependency
```gradle
implementation 'org.springframework.kafka:spring-kafka'
```

## application config/ application.yaml
```yaml
spring:
  application:
    name: spring-kafka
  kafka:
    bootstrap-servers: 127.0.0.1:9092
    consumer:
      group-id: test-group
      auto-offset-reset: earliest
      key-deserializer: org.apache.kafka.common.serialization.StringDeserializer
      value-deserializer: org.apache.kafka.common.serialization.StringDeserializer
    producer:
      key-serializer: org.apache.kafka.common.serialization.StringSerializer
      value-serializer: org.apache.kafka.common.serialization.StringSerializer
      retries: 3
      properties:
        max.in.flight.requests.per.connection: 1
        enable.idempotence: true
        acks: all

app:
  kafka:
    topic: demo-topic
```

## Sample Producer
```java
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
}
```

## Simple consumer
```java
@Service
@Slf4j
public class KafkaConsumerService {

    @KafkaListener(topics = "${app.kafka.topic}", groupId = "demo-group")
    public void consumer1(String message) {
        logMessage("Consumed message by consumer 1: " + message);
    }

    private void logMessage(String message) {
       log.info(message);
    }
}
```

---
# 📘 Kafka Key Terms Explained with Examples

- [Refer Here](./Kafka%20Key%20terminology.md)

--- 

# Questions and Answers

- [Zookeeper](./kafka%20zookeeper%20questions.md)
- [Kraft](./kafka%20kraft%20question.md)
- [Zookeeper vs Kraft](./zookeper%20vs%20kraft.md)
- [Brokers](./kafka%20broker%20questions.md)
- [Partitions](./kafka%20partition%20questions.md)
- [Replicas](./kafka%20replica%20questions.md)
- [ISR(In Sync Replica)](./kafka%20ISR(In%20Sync%20Replica).md)
- [Producers](./kafka%20producer%20questions.md)
- [Consumers](./kafka%20consumer%20questions.md)
- [Advance Topics](./Advanced%20Kafka%20Internals.md)
- [Producers vs Consumers](./Producer%20vs%20consumer.md)

# Kafka Summary
- [Summary](./kafka%20summary%20map.md)


