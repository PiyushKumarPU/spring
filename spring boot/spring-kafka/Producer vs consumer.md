# 🔄 Kafka Producer vs Consumer

| Feature               | **Producer**                                                                 | **Consumer**                                                                 |
|------------------------|-------------------------------------------------------------------------------|-------------------------------------------------------------------------------|
| **Role**              | Publishes (writes) messages into Kafka topics                                 | Subscribes (reads) messages from Kafka topics                                |
| **Direction**         | Data flows **into** Kafka                                                     | Data flows **out of** Kafka                                                  |
| **Target**            | Sends messages to a topic (partition chosen by key/partitioner)               | Reads messages from one or more partitions of a topic                        |
| **Ordering Guarantee**| Maintains order within a partition (if same key used)                         | Reads messages in the order stored within a partition                        |
| **Acknowledgment (acks)** | Requires 0, 1, or all ISR acknowledgments                                | Commits offsets to track read progress                                       |
| **Idempotence / EOS** | Supports idempotence & transactions → prevents duplicates                     | Uses committed offsets → ensures at-least-once or exactly-once semantics     |
| **Batching**          | Batches messages before sending (improves throughput)                         | Batches records fetched from partitions per poll request                     |
| **Error Handling**    | Retries on failure (e.g., leader not available)                               | Can reprocess messages if offsets not committed                              |
| **Scaling**           | Multiple producers can publish to same topic (no coordination needed)         | Consumer groups scale horizontally → partitions divided among consumers      |
| **Load Distribution** | Decides partition using key / round-robin / custom logic                      | Partition ownership assigned by group coordinator                            |
| **Offset Responsibility** | Doesn’t track offsets (only appends data)                                | Manages offsets via `__consumer_offsets`                                     |
| **Push vs Pull**      | **Pushes** messages into brokers                                              | **Pulls** messages by polling brokers                                        |
| **Example Use Case**  | Order service producing `order-created` events                                | Shipping service consuming events to trigger delivery                        |

---

# ✅ Interview One-Liner
**“A producer pushes data into Kafka topics (choosing partitions, ensuring durability with acks, supporting idempotence),  
while a consumer pulls data out of Kafka topics (tracking progress with offsets, scaling via consumer groups).  
Producers = write side, Consumers = read side of Kafka’s pipeline.”**
