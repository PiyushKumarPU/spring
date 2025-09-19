# 🔄 Kafka ISR (In-Sync Replica) – Questions with Answers

---

## 1. What is ISR in Kafka?
**Answer**:  
- ISR = **In-Sync Replicas** → the set of replicas (leader + followers) fully caught up with the leader’s data.  

**Analogy**: Clerks copying a logbook. Only clerks with the **latest entries** are in ISR.  

---

## 2. How does a replica qualify to be part of ISR?
**Answer**: A replica must:  
- Be **alive**.  
- Not lag too far behind the leader.  
- Keep up with replication within `replica.lag.time.max.ms`.  

---

## 3. Can the ISR contain only the leader?
**Answer**: Yes ✅  
- If all followers fall behind → only leader remains in ISR.  
- Risky → no redundancy, only **one copy exists**.  

---

## 4. What happens if a follower falls behind the leader?
**Answer**:  
- Kafka **removes it** from ISR.  
- It continues syncing in background.  
- Cannot be promoted to leader until it rejoins ISR.  

---

## 5. How does Kafka decide when to remove a replica from ISR?
**Answer**:  
- If a follower hasn’t caught up within `replica.lag.time.max.ms`, it is removed.  
- Prevents promoting **stale replicas**.  

---

## 6. How does Kafka decide when to add a replica back to ISR?
**Answer**:  
- Once a follower catches up within lag threshold → **re-added to ISR**.  

---

## 7. Can ISR size ever be greater than replication factor?
**Answer**: No ❌  
- ISR ⊆ Replication Factor.  

---

## 8. Can ISR size ever be greater than the number of brokers?
**Answer**: No ❌  
- ISR size capped by replication factor.  
- RF ≤ number of brokers.  

---

## 9. What happens if all replicas except the leader fall out of ISR?
**Answer**:  
- ISR = {leader only}.  
- If leader crashes → **no safe failover**, risk of data loss.  

---

## 10. What happens if the leader itself goes down and no ISR is available?
**Answer**:  
- Partition becomes **unavailable**.  
- If `unclean.leader.election.enable=true` → out-of-sync replica may be promoted → risk of data loss.  

---

## 11. How does ISR affect producer acknowledgements (`acks=all`)?
**Answer**:  
- `acks=all` waits for **all replicas in ISR**.  
- If ISR shrinks → fewer replicas need to ack.  
- If ISR = {leader only} → `acks=all` = leader-only ack.  

---

## 12. What’s the impact of `min.insync.replicas` on ISR?
**Answer**:  
- Defines **minimum ISR size** required for writes with `acks=all`.  
- If ISR < `min.insync.replicas` → producer requests fail with `NOT_ENOUGH_REPLICAS`.  

**Example**: RF=3, `min.insync.replicas=2`. If only leader remains → producers can’t write.  

---

## 13. What is the trade-off between ISR size and latency?
**Answer**:  
- Larger ISR → higher durability, more replication acks → **higher latency**.  
- Smaller ISR → lower latency but **higher risk of data loss**.  

**Example**:  
- Banking → prioritize durability (large ISR).  
- Logging → prioritize speed (small ISR).  

---

## 14. What happens during a network partition (split-brain) in ISR management?
**Answer**:  
- Some followers may be falsely considered **out of sync**.  
- ISR shrinks → reduced durability.  
- If leader is cut off → controller may elect new leader elsewhere → risk of **duplicate leaders**.  

---

## 15. How can ISR shrink/expand frequently, and why is it dangerous?
**Answer**:  
- ISR may oscillate if **network unstable** or followers lag intermittently.  
- Frequent shrink/expand = unstable cluster → high producer retries, throttling.  

**Best practice**: Tune replication configs + monitor ISR stability.  

# ✅ Quick Recap (Replicas)
- **Replication Factor (RF)** = number of copies of each partition.  
- **Leader replica** handles reads/writes; **followers** sync from leader.  
- Replication ensures **fault tolerance** and **durability**.  
- **Unclean leader election** risks data loss (out-of-sync replica promoted).  
- **Preferred replica election** restores balance to original leaders.  