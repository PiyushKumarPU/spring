# 📨 Kafka Producers – Questions with Answers

---

## 1. What is a Kafka producer?
**Answer**:  
- A **producer** = client application that publishes messages (records) to Kafka topics.  
- Decides which partition to send to, and sends data to the broker hosting the leader.  

**Analogy**: A producer = **person dropping letters** into mailboxes (topics/partitions).  

---

## 2. How does a producer decide which partition to send a message to?
**Answer**:  
- **Partition key provided** → hash function → consistent mapping.  
- **No key** → round-robin.  
- **Custom partitioner** → user-defined logic.  

---

## 3. What happens if you don’t provide a key to a producer record?
**Answer**:  
- Messages are distributed **round-robin** across partitions.  
- Good load balancing, but **no ordering guarantees** across partitions.  

---

## 4. What happens if you always provide the same key?
**Answer**:  
- All messages with the same key → same partition.  
- Ordering guaranteed for that key.  

**Example**: All `orderId=123` events → same partition.  

---

## 5. What are idempotent producers, and why are they important?
**Answer**:  
- **Idempotent producers** prevent duplicate messages when retries occur.  
- Uses **producer IDs + sequence numbers**.  
- Enables **exactly-once semantics (EOS)**.  

---

## 6. What is the role of acks in producers?  
**Answer**:  
- `acks=0` → fire & forget (fast, no durability).  
- `acks=1` → leader confirms write (fast, some risk).  
- `acks=all` → leader + all ISR confirm (safest, highest latency).  

---

## 7. What is the difference between synchronous and asynchronous send?
**Answer**:  
- **Synchronous** → producer waits for broker ack (blocking).  
- **Asynchronous** → producer sends & moves on, ack via callback.  

**Analogy**:  
- Sync = waiting in line for receipt.  
- Async = dropping letter in postbox & leaving.  

---

## 8. What is batching in Kafka producer, and why is it useful?
**Answer**:  
- Groups multiple records into a **single batch** before sending.  
- Reduces network calls, increases throughput.  
- Controlled by `batch.size`.  

---

## 9. How does `linger.ms` affect producer performance?
**Answer**:  
- Producer waits up to `linger.ms` before sending a batch.  
- Allows more records to accumulate → better compression, higher throughput.  
- Trade-off: Slightly higher latency.  

---

## 10. How does `compression.type` work in producers?
**Answer**:  
- Messages compressed before sending.  
- Less network + disk usage.  
- Supported: `gzip`, `snappy`, `lz4`, `zstd`.  
- Best for **high throughput** (e.g., logging).  

---

## 11. What is the producer’s retry mechanism?
**Answer**:  
- On failure (network issue, leader not available) → producer retries.  
- Controlled by `retries` + `retry.backoff.ms`.  
- With idempotence → **no duplicates**.  

---

## 12. How does Kafka guarantee ordering with multiple producers?
**Answer**:  
- Ordering **only within a partition**.  
- Multiple producers writing to same partition with same key → ordering preserved.  
- Across partitions → **no ordering guarantee**.  

---

## 13. What happens if a producer writes to a partition whose leader is down?
**Answer**:  
- Initial request fails.  
- Producer retries → after leader election, reroutes.  
- **Metadata refresh** ensures correct leader.  

---

## 14. What are Kafka producer transactions?
**Answer**:  
- Transactions ensure a set of messages across partitions are **committed atomically**.  
- All or nothing.  
- Critical for **exactly-once processing** in streaming pipelines.  

---

## 15. How do exactly-once semantics (EOS) work in producers?
**Answer**:  
- Achieved with **idempotence + transactions**.  
- Idempotence → no duplicates on retries.  
- Transactions → atomic writes across partitions/topics.  
- Together → **EOS end-to-end**.  

---

✅ Quick Recap (Producers)
- **Producer = publisher** that writes records to topics.  
- Partition choice → **key (hash), round-robin (null key), or custom logic**.  
- Ordering only guaranteed **within a partition**.  
- **Idempotent producers** = no duplicates on retries.  
- **Transactions** = atomic writes across partitions (enable EOS).  
- **acks + min.insync.replicas** → define durability guarantees.  
- `acks` setting defines durability:  
  - `0` = fire-and-forget  
  - `1` = leader ack only  
  - `all` = all ISR ack  
- **Batching + compression** improve throughput. 
