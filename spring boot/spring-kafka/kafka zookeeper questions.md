# 🦓 Kafka ZooKeeper – Questions with Answers

---

## 1. What is ZooKeeper in Kafka?
**Answer**:  
- ZooKeeper = distributed coordination service used by older Kafka versions.  
- Kafka used ZooKeeper to store **cluster metadata** and help with **leader election**.  

**Analogy**: ZooKeeper = **head office** tracking which broker does what.  

---

## 2. Why was ZooKeeper originally required for Kafka?
**Answer**: Kafka needed external support for:  
- Broker registration.  
- Leader election.  
- Metadata storage.  
- ZooKeeper already solved these → reused.  

---

## 3. What metadata does ZooKeeper store for Kafka?
**Answer**:  
- Broker info (IDs, addresses).  
- Topics, partitions, replication assignments.  
- Controller election.  
- ACLs.  
- Consumer offsets (in older versions, < 0.9).  

---

## 4. What is the role of the controller broker and how does ZooKeeper help?
**Answer**:  
- One broker elected as **controller** via ZooKeeper.  
- Controller manages:  
  - Partition leadership changes.  
  - Replica reassignments.  
  - Broker join/leave events.  

---

## 5. How does leader election work with ZooKeeper?
**Answer**:  
- ZooKeeper tracks brokers.  
- When leader crashes → controller (via ZooKeeper) picks new ISR replica as leader.  

---

## 6. What happens if ZooKeeper goes down?
**Answer**:  
- Kafka brokers **keep running** if already started.  
- But → no new brokers can join, no partitions can be created, no failover possible.  

**Analogy**: If **head office burns down**, existing branches run, but no new assignments possible.  

---

## 7. Can Kafka run without ZooKeeper?
**Answer**:  
- Before Kafka 2.8 → **No ❌** (mandatory).  
- From Kafka 2.8 → **Yes ✅** in **KRaft mode**.  

---

## 8. Difference: ZooKeeper quorum vs Kafka ISR?
**Answer**:  
- **ZooKeeper quorum** = majority of ZooKeeper nodes must agree (metadata).  
- **Kafka ISR** = replicas up-to-date with leader (data).  

**Analogy**: Quorum = **board of directors**, ISR = **project team** up-to-date.  

---

## 9. Minimum number of ZooKeeper nodes for fault tolerance?
**Answer**:  
- Minimum = **3 nodes** (quorum = 2).  
- General rule = use **odd numbers**.  

---

## 10. What is the impact of network partition in ZooKeeper?
**Answer**:  
- If quorum breaks → Kafka can’t make new metadata decisions.  
- No leader election → possible cluster unavailability.  

---

## 11. How does ZooKeeper detect broker liveness?
**Answer**:  
- Brokers maintain **ephemeral nodes** in ZooKeeper.  
- If broker crashes or disconnects → node deleted → controller reacts.  

---

## 12. Why is ZooKeeper a bottleneck in large Kafka clusters?
**Answer**:  
- Too many metadata updates (hundreds of brokers, thousands of topics).  
- Overloads ZooKeeper → limits scalability.  

---

## 13. How are ACLs managed in ZooKeeper vs Kafka?
**Answer**:  
- **ZooKeeper ACLs** → secure metadata.  
- **Kafka ACLs** → secure topics/partitions.  
- Both had to be managed separately → complex.  

---

## 14. What happens during ZooKeeper session expiration?
**Answer**:  
- If broker loses ZooKeeper connection beyond timeout → ephemeral node deleted.  
- Controller assumes broker is dead → triggers **leader re-election**.  

---

## 15. Why is Kafka moving away from ZooKeeper?
**Answer**:  
- Reduce external dependency.  
- Improve **scalability** and **latency**.  
- Unify metadata + logs in Kafka → **KRaft mode**.  

---

# ✅ Quick Recap (ZooKeeper-level)
- ZooKeeper stored **cluster metadata** and managed **leader election**.  
- **Quorum = ZooKeeper node agreement**, **ISR = replica agreement**.  
- Needed **odd number of ZooKeeper nodes** for fault tolerance.  
- Main drawback = **bottleneck in large clusters**.  
- Kafka replaced it with **KRaft (self-managed metadata)**.  
