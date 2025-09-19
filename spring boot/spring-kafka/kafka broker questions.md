# Questions and Answers

# 📨 Kafka Broker Questions & Answers

---

## 1. What happens if a Kafka broker goes down?
**Answer**:  
- Any partitions for which that broker was the leader will become temporarily unavailable.  
- Kafka (via ZooKeeper/KRaft) will trigger a **leader election**, promoting an in-sync follower as the new leader.  
- Producers/consumers connected to the old leader broker will reconnect to the new leader.  

**Analogy**: If one **post office** shuts down, the head office assigns its workload to another nearby branch.  

---

## 2. Can a single broker hold multiple partitions of the same topic?
**Answer**: Yes ✅  
- Kafka distributes partitions across brokers.  
- If there are fewer brokers than partitions, a broker can host multiple partitions of the same topic.  

**Example**: Topic `orders` with 6 partitions, cluster with 3 brokers → each broker hosts 2 partitions.  

---

## 3. Can a single partition span across multiple brokers?
**Answer**: No ❌  
- A partition is **always fully stored** on a single broker (leader + replicas on other brokers).  
- Only replicas of the partition can exist on other brokers.  

**Analogy**: A **book** (partition) can’t be split between two libraries, but **copies** (replicas) can exist in multiple libraries.  

---

## 4. What is the maximum number of brokers a Kafka cluster can have?
**Answer**:  
- No strict hard limit, but practical deployments run **hundreds to a few thousand brokers**.  
- Scaling depends on use case, hardware, and partition distribution.  

**Example**: LinkedIn runs clusters with several **thousand brokers**.  

---

## 5. Can one broker act as both a leader and a follower at the same time?
**Answer**: Yes ✅  
- A broker can be the **leader** for some partitions and a **follower** for others.  
- This ensures **load balancing**.  

**Example**: Broker 1 is leader for `orders-p1` but follower for `orders-p2`.  

---

## 6. What happens if all brokers in a Kafka cluster go down?
**Answer**:  
- The cluster becomes completely **unavailable**.  
- When brokers restart, Kafka restores state using **logs on disk**.  
- If unclean leader election is enabled, **data loss may occur**.  

---

## 7. Can a broker run without ZooKeeper/KRaft?
**Answer**:  
- **No ❌** for older versions — brokers depend on ZooKeeper.  
- ✅ From Kafka 2.8+, brokers can run in **KRaft mode** (ZooKeeper-free).  

---

## 8. What is the role of the controller broker?
**Answer**:  
- One broker is elected as the **controller**.  
- Responsibilities:  
  - Manage **partition leadership changes**  
  - Handle **broker joins/leaves**  
  - Coordinate **replica reassignments**  
- If the controller fails → another broker is elected.  

---

## 9. How do brokers handle storage?
**Answer**:  
- Each partition log is stored on **disk**.  
- Data is written **sequentially** (fast), avoiding random I/O.  
- Kafka relies on **OS page cache** for performance.  

**Analogy**: Brokers are like **librarians** writing diaries, always appending new entries.  

---

## 10. What’s the difference between broker ID and broker hostname?
**Answer**:  
- **Broker ID** → Unique numeric identifier inside the cluster.  
- **Hostname/IP** → How clients connect.  
- If a broker restarts, it must retain the **same broker ID** to rejoin correctly.  

---

## 11. Can brokers rebalance partitions automatically?
**Answer**: No ❌  
- Kafka does **not** automatically redistribute partitions when new brokers are added.  
- Admin tools (e.g., `kafka-reassign-partitions.sh`) are required.  

---

## 12. What happens if two brokers have the same broker ID?
**Answer**:  
- Kafka rejects the **duplicate broker**.  
- Only one can join the cluster → prevents metadata conflicts.  

---

## 13. How does Kafka ensure load balancing across brokers?
**Answer**:  
- Kafka tries to evenly distribute partitions when topics are created.  
- Perfect balance is not guaranteed → manual reassignment may be needed.  

**Example**: 6 partitions, 3 brokers → ideally each broker gets 2 partitions.  

---

## 14. Can we change broker ID after cluster setup?
**Answer**: Yes, but risky ⚠️  
- Changing broker ID without cleaning metadata → Kafka treats it as a **new broker**, breaking assignments.  
- **Best practice**: Keep broker IDs **stable**.  

---

## 15. What happens if a broker runs out of disk space?
**Answer**:  
- Broker rejects new produce requests for partitions stored on that disk.  
- Producers may see `NOT_ENOUGH_REPLICAS` or `DISK_FULL` errors.  
- Can trigger **backpressure** cluster-wide.  

**Best practice**: Monitor disk usage + configure log retention policies.  


# ✅ Quick Recap (Partitions)

- **Partition = unit of parallelism** in Kafka.  
- **Ordering** is guaranteed **only within a partition**, not across partitions.  
- **Partitions can be increased** after topic creation, but **cannot be decreased**.  
- **Null key** → messages distributed round-robin across partitions.  
- **Partition skew** → causes uneven load and performance bottlenecks.  
- **Leader election** ensures partition availability if the leader broker fails.  
