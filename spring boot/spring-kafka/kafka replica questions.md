# 📑 Kafka Replica – Questions with Answers

---

## 1. What is a replica in Kafka? Difference between leader and follower replica?
**Answer**:  
- A **replica** = copy of a partition’s log.  
- **Leader replica** → handles all reads/writes.  
- **Follower replica** → copies data from leader, acts as backup.  

**Analogy**: Leader = **main clerk** writing in the logbook, followers = **assistants** making photocopies.  

---

## 2. Why does Kafka use replication? What problems does it solve?
**Answer**:  
- Ensures **fault tolerance** and **durability**.  
- If leader crashes, another replica can take over.  

**Example**: RF=3 → if 1 broker fails, 2 copies still safe.  

---

## 3. What is the replication factor in Kafka? What does it mean if RF=1?
**Answer**:  
- Replication factor = number of partition copies across brokers.  
- RF=1 → only one copy (leader) exists → **no fault tolerance**.  

**Example**: Broker fails with RF=1 → data lost.  

---

## 4. Can the replication factor be more than the number of brokers in a cluster?
**Answer**: No ❌  
- RF ≤ number of brokers.  
- Otherwise Kafka has nowhere to place replicas.  

---

## 5. What happens if RF = number of brokers, and one broker fails?
**Answer**:  
- All partitions had replicas across all brokers.  
- Cluster still works, but **fault tolerance reduced** until broker recovers.  

**Example**: 3 brokers, RF=3 → if 1 fails, 2 replicas remain.  

---

## 6. How does Kafka ensure consistency between leader and follower replicas?
**Answer**:  
- Followers **pull data asynchronously** from leader.  
- Only replicas in **ISR (In-Sync Replica set)** are safe.  
- `acks=all` → producer waits for ISR confirmation.  

---

## 7. Can a follower replica serve read requests directly?
**Answer**: No ❌ (by default).  
- Clients read only from leader → ensures **strong consistency**.  
- Serving from followers could cause **stale reads**.  

---

## 8. What happens if a follower replica falls too far behind the leader?
**Answer**:  
- Kafka removes it from **ISR**.  
- It keeps syncing in background.  
- Cannot become leader until caught up.  

---

## 9. What happens if the leader replica of a partition crashes?
**Answer**:  
- Controller broker elects a new leader from ISR.  
- Producers/consumers automatically reroute.  

---

## 10. What is unclean leader election? Why is it dangerous?
**Answer**:  
- If no ISR available → Kafka may promote an **out-of-sync replica** as leader.  
- Prevents downtime but risks **data loss**.  

**Example**: Payment written to leader before crash → missing in OOS replica → lost.  

---

## 11. How does Kafka decide which replica becomes the new leader?
**Answer**:  
- Prefers **ISR member**.  
- By default → first ISR replica in list.  
- **Preferred leader election** restores original leader if needed.  

---

## 12. What happens if all replicas of a partition are down?
**Answer**:  
- Partition becomes **unavailable**.  
- No reads/writes until a replica recovers.  
- If `unclean.leader.election.enable=true` → Kafka may force OOS replica → risk of data loss.  

---

## 13. What is a preferred replica? How does Kafka handle it?
**Answer**:  
- **Preferred replica** = broker originally assigned as leader.  
- Kafka can run **preferred replica election** → balances leadership back, avoids hotspots.  

---

## 14. Can you change the replication factor of an existing topic?
**Answer**: Yes ✅  
- Requires **admin operation** (reassign partitions).  
- Kafka adds new replicas to brokers and syncs.  

**Example**: Increase RF from 2 → 3 by adding replica.  

---

## 15. What’s the impact of setting `min.insync.replicas` with RF?
**Answer**:  
- `min.insync.replicas` = minimum replicas that must ack a write.  
- If not enough in-sync replicas → Kafka rejects produce request.  

**Example**: RF=3, min.insync.replicas=2 → at least 2 replicas must confirm → higher durability, but producer failures possible if replicas down.  
