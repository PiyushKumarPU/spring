# 👥 Kafka Consumers – 15 Questions with Answers

---

## 1. What is a Kafka consumer?
**Answer**:  
- A **consumer** = client application that reads messages from topics.  
- Consumers subscribe to topics and **poll data** from partitions.  

**Analogy**: A consumer = **reader borrowing books** (messages) from **library shelves** (partitions).  

---

## 2. What is a consumer group?
**Answer**:  
- A **set of consumers** working together to consume a topic.  
- Each partition → consumed by only one consumer in the group.  

**Analogy**: A **team of clerks** splitting mailbags so no letter is processed twice.  

---

## 3. How does Kafka distribute partitions among consumers in a group?
**Answer**:  
- Kafka uses the **group coordinator** to assign partitions.  
- Goal = balanced distribution.  
- If consumers > partitions → some consumers stay idle.  

---

## 4. Can two consumers in different groups read the same partition?
**Answer**: Yes ✅  
- Different groups are independent.  
- Each group maintains its own offsets.  

**Example**: One group = billing, another = analytics → both read `orders`.  

---

## 5. Can two consumers in the same group read the same partition?
**Answer**: No ❌  
- Within a group, only one consumer owns a partition at a time.  
- Prevents duplicate processing.  

---

## 6. What is consumer offset? Where is it stored?
**Answer**:  
- Offset = position of last message read in a partition.  
- Stored in Kafka topic: `__consumer_offsets`.  

---

## 7. What happens if a consumer crashes before committing offset?
**Answer**:  
- On restart → resumes from **last committed offset**.  
- Messages after that offset are **reprocessed**.  
- Guarantees **at-least-once delivery**.  

---

## 8. Difference: `enable.auto.commit=true` vs manual commit?
**Answer**:  
- `enable.auto.commit=true` → offsets auto-committed at intervals.  
- **Manual commit** → app controls when to commit (after successful processing).  
- Best practice = **manual commit** for reliability.  

---

## 9. How does rebalancing work in consumer groups?
**Answer**:  
- Triggered when:  
  - New consumer joins.  
  - Existing consumer crashes.  
  - Topic partitions change.  
- Partitions reassigned among consumers.  

---

## 10. What is the impact of partition rebalancing on consumers?
**Answer**:  
- During rebalance → consumers **pause consuming**.  
- Too many rebalances → performance issues.  

---

## 11. Difference: `earliest` vs `latest` offset reset?
**Answer**:  
- `earliest` → start from beginning of partition.  
- `latest` → start from end (only new messages).  

**Example**: New consumer joins → config decides if it reads full history or only new data.  

---

## 12. How does `max.poll.records` affect consumer performance?
**Answer**:  
- Limits number of records returned per poll.  
- Larger = higher throughput, higher memory use.  
- Smaller = lower latency, more poll calls.  

---

## 13. What is consumer lag, and how is it measured?
**Answer**:  
- Lag = difference between **latest offset** and **consumer’s committed offset**.  
- High lag = consumer slow or overloaded.  
- Monitored via Kafka metrics / tools (Kafka Manager, Burrow).  

---

## 14. How does Kafka handle slow consumers?
**Answer**:  
- Messages retained until **retention period expires**.  
- Slow consumers can catch up if within retention.  
- If too slow → risk of missing data after expiry.  

---

## 15. Difference: push-based (RabbitMQ) vs pull-based (Kafka)?
**Answer**:  
- RabbitMQ = **push-based** → broker pushes messages.  
- Kafka = **pull-based** → consumers poll at their own pace.  
- Advantage: Kafka consumers control throughput, prevent overload.  

---

# ✅ Quick Recap (Consumer-level)
- **Consumer = reader**, **Consumer group = team**.  
- One partition → consumed by only one consumer in a group.  
- Offsets stored in `__consumer_offsets`.  
- **Rebalancing** ensures fair distribution but causes temporary pauses.  
- **Consumer lag** = key health metric.  
- Kafka is **pull-based** → consumers decide pace.  
