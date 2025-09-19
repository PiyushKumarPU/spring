# 📂 Kafka Partition - Questions with Answers

---

## 1. What is a partition in Kafka? How is it different from a topic?
**Answer**:  
- A **topic** is a logical category (e.g., `orders`).  
- A **partition** is a physical log file storing messages for that topic.  
- A topic can have multiple partitions.  

**Analogy**: Topic = **library section** ("Fiction"), partitions = **bookshelves** inside it.  

---

## 2. Why does Kafka use partitions? How do partitions enable scalability?
**Answer**:  
- Partitions allow data to be split and stored across multiple brokers.  
- Enables **parallelism** → multiple consumers can read in parallel.  

**Example**: `orders` topic with 6 partitions → 6 consumers can process concurrently.  

---

## 3. Can a single partition span across multiple brokers? Why/why not?
**Answer**: No ❌  
- A partition is **fully stored** on one leader broker.  
- Other brokers may have replicas, but the partition is not split.  

**Analogy**: A **diary** (partition) can’t be split across offices, but **photocopies** (replicas) can exist elsewhere.  

---

## 4. How does Kafka decide which broker stores which partition?
**Answer**:  
- Controlled by the **controller broker**, based on:  
  - Number of partitions  
  - Number of brokers  
  - Replication factor  
- Goal = **even distribution** across brokers.  

---

## 5. Can we increase the number of partitions after topic creation? What are the side effects?
**Answer**: Yes ✅  
- Kafka allows increasing partitions.  
- Side effect: **ordering is lost** across old vs. new partitions since keys may hash differently.  

**Analogy**: Adding new **bookshelves** to a library → old books stay, new ones may go elsewhere.  

---

## 6. Can we decrease the number of partitions after topic creation? Why not?
**Answer**: No ❌  
- Merging partitions risks **data loss** and **ordering violations**.  

**Analogy**: You can’t merge **bookshelves** without mixing up pages.  

---

## 7. What happens to partition data if we delete and recreate a topic with fewer partitions?
**Answer**:  
- Old data is **permanently deleted**.  
- New topic starts with fresh partitioning.  
- Destructive approach → not safe for "shrinking" partitions.  

---

## 8. How does Kafka maintain message ordering within a partition?
**Answer**:  
- Messages are written sequentially with **incremental offsets**.  
- Kafka guarantees order **within a partition**, not across partitions.  

**Example**: All `orderId=123` events go to the same partition → ordering preserved.  

---

## 9. What happens to ordering if the number of partitions is increased?
**Answer**:  
- Existing partitions keep order.  
- But **new keys may hash differently** → global order not guaranteed.  

**Analogy**: Adding new **bookshelves** → old shelves remain ordered, new books may scatter.  

---

## 10. Can two different keys end up in the same partition? How does Kafka decide this?
**Answer**: Yes ✅  
- Kafka applies a **hash function** to the key → modulo partition count.  
- Different keys can hash to the same partition.  

---

## 11. What happens if the partition key is null? How does Kafka assign partitions?
**Answer**:  
- Kafka uses **round-robin strategy** for null keys.  
- Messages are evenly spread across partitions.  

**Example**: Null-key events for `orders` → distributed randomly.  

---

## 12. What happens if the leader partition goes down? How is a new leader chosen?
**Answer**:  
- One of the **in-sync replicas (ISR)** is promoted as the new leader.  
- Producers/consumers automatically reroute to the new leader.  

---

## 13. Can a partition exist without a leader? What happens to producers and consumers?
**Answer**: Yes, temporarily.  
- If no ISR is available → partition becomes **unavailable**.  
- Producers cannot write, consumers cannot read until a leader is elected.  

**Example**: Leader crashes, no replica is caught up → partition unavailable.  

---

## 14. What is partition skew? How does it affect performance?
**Answer**:  
- **Partition skew** = uneven traffic load across partitions.  
- Leads to **hotspots** → some brokers overloaded, others idle.  

**Example**: All messages hashing to partition 0 → one broker overloaded.  

---

## 15. How many partitions should I create for a topic? What factors decide this?
**Answer**:  
Factors:  
- Expected **throughput** (more partitions = more parallelism).  
- Number of **consumers** (at least as many partitions as consumers).  
- **Hardware limits** (too many partitions = overhead).  

**Rule of thumb**: Start small (6–12 partitions) → scale based on workload.  
