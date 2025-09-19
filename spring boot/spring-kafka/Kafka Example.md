# Spring Kafka Learning Project - AI Coding Guidelines

## Project Overview
This is a Spring Boot 3.5.6 application demonstrating Apache Kafka integration patterns for learning purposes. The project showcases producer-consumer messaging, topic administration, and HTTP-based message publishing.

## Architecture & Service Boundaries

### Core Components Structure
```
com.learning.kafka/
├── SpringKafkaApplication.java    # Main app with @EnableScheduling
├── config/KafkaConfig.java        # Topic auto-creation (3 partitions, RF=3)
├── producer/KafkaProducerService   # Template-based publishing + scheduler
├── consumer/KafkaConsumerService   # Multi-listener with concurrency=3
├── admin/KafkaAdminService         # Topic management operations
└── web/controller/MessageController # REST API for manual publishing
```

### Message Flow Pattern
- **Producer**: Uses `KafkaTemplate<String, String>` for async publishing with callback logging
- **Consumer**: Multiple `@KafkaListener` methods on same topic with `demo-group` for load balancing
- **Concurrency**: Consumer configured for 3 concurrent threads (matches partition count)

## Development Conventions

### Configuration Management
- **Topic Configuration**: Centralized in `application.yaml` under `app.kafka.topic: demo-topic`
- **Connection**: Local Kafka cluster at `127.0.0.1:9092`
- **Producer Settings**: Idempotent with `acks=all`, `retries=3`, `max.in.flight.requests.per.connection=1`
- **Consumer Settings**: `auto-offset-reset: earliest`, deserializes String key-value pairs

### Service Layer Patterns
- **Lombok Integration**: Use `@RequiredArgsConstructor`, `@Slf4j` for dependency injection and logging
- **Configuration Injection**: `@Value("${app.kafka.topic}")` for topic name references
- **Async Callbacks**: Producer uses `.thenAccept()` for delivery confirmation logging

### Scheduled Operations
- **Auto-Publishing**: `@Scheduled(fixedRate = 10000, initialDelay = 20000)` sends test messages every 10 seconds
- **Message Format**: `"Hello Kafka " + System.currentTimeMillis()` for timestamp tracking

## Build & Runtime

### Gradle Commands
```bash
./gradlew bootRun                 # Start application
./gradlew build                   # Compile and package
./gradlew test                    # Run tests (basic context loading)
```

### Required Infrastructure
- **Kafka Cluster**: Must be running on localhost:9092 before startup
- **Topic Creation**: Auto-created via `NewTopic` bean (3 partitions, replication factor 3)

### REST Endpoints
- `POST /api/kafka/publish?message=text` - Manual message publishing
- `GET /api/kafka/topics` - List available topics via AdminClient

## Key Files for Kafka Integration
- `application.yaml` - All Kafka connection and behavior configuration
- `KafkaConfig.java` - Topic auto-creation and bean definitions
- `KafkaProducerService.java` - Publishing patterns and scheduling
- `KafkaConsumerService.java` - Multi-consumer concurrency patterns

## Debugging & Monitoring
- **Producer Metrics**: Config logged at startup via `@PostConstruct`
- **Consumer Activity**: Thread name logged for each consumed message
- **Delivery Confirmation**: Async callbacks log topic-partition-offset details
- **Log Levels**: Kafka client logging reduced to WARN to minimize noise

When adding new features, follow the established patterns: separate services by responsibility (producer/consumer/admin), use YAML for configuration, and leverage Spring's dependency injection with Lombok annotations.