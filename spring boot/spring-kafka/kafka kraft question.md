# ⚡ Kafka KRaft – Questions with Answers

---

## 1. What is KRaft in Kafka?
**Answer**:  
- **KRaft = Kafka Raft Metadata mode**.  
- Removes dependency on ZooKeeper → manages metadata inside Kafka using **Raft consensus algorithm**.  

---

## 2. How is KRaft different from ZooKeeper-based Kafka?
**Answer**:  
- **ZooKeeper** → external service managing cluster metadata.  
- **KRaft** → metadata stored in internal topic (`__cluster_metadata`) and replicated via Raft.  

**Analogy**: ZooKeeper = **separate head office**, KRaft = Kafka **runs its own head office**.  

---

## 3. Which Kafka version introduced KRaft?
**Answer**:  
- Kafka **2.8.0** → early preview.  
- Kafka **3.3+** → production-ready.  
- Kafka **4.0** → ZooKeeper fully removed.  

---

## 4. What problem does KRaft solve?
**Answer**:  
- Removes **external dependency** (ZooKeeper).  
- Improves **scalability** and **metadata handling**.  
- Reduces **latency** in leader elections and metadata updates.  

---

## 5. How does KRaft handle metadata storage?
**Answer**:  
- Metadata stored as a **log** in internal topic.  
- Managed by **controller quorum** (KRaft controllers).  

---

## 6. What is the role of the quorum in KRaft?
**Answer**:  
- A **quorum of controllers** must agree on metadata updates.  
- Ensures **consistency & fault tolerance**.  
- Formula → majority (N/2 + 1) needed.  

---

## 7. What is a controller quorum in KRaft?
**Answer**:  
- A **group of dedicated brokers** acting as controllers.  
- Responsible for **metadata management & leader election**.  

**Example**: 5-node quorum → needs at least 3 controllers alive.  

---

## 8. Can KRaft and ZooKeeper co-exist in the same cluster?
**Answer**: No ❌  
- A cluster runs in **either ZooKeeper mode or KRaft mode**, never both.  

---

## 9. How does leader election work in KRaft?
**Answer**:  
- Uses **Raft consensus algorithm**.  
- One controller elected as **leader controller**.  
- Leader manages partition leadership, replica reassignments, etc.  

---

## 10. How does KRaft improve scalability over ZooKeeper?
**Answer**:  
- ZooKeeper struggled with **very large clusters**.  
- KRaft scales better → metadata stored in Kafka logs, distributed across controllers.  

---

## 11. What are metadata log segments in KRaft?
**Answer**:  
- Similar to partition logs → metadata stored as **log segments**.  
- Makes metadata **replayable & fault-tolerant**.  

---

## 12. What happens if a controller node in KRaft fails?
**Answer**:  
- Raft consensus elects a **new leader controller**.  
- Cluster continues if **quorum maintained**.  

---

## 13. What is the migration path from ZooKeeper → KRaft?
**Answer**:  
- Supported since Kafka **3.3+**.  
- Steps:  
  1. Upgrade brokers to KRaft-supported version.  
  2. Migrate metadata from ZooKeeper → Kafka metadata log.  
  3. Switch cluster to KRaft mode.  

---

## 14. What are the deployment modes in KRaft?
**Answer**:  
- **Combined mode** → brokers also act as controllers (small clusters).  
- **Dedicated mode** → separate controller quorum + brokers (large, production).  

---

## 15. Is ZooKeeper fully removed from latest Kafka versions?
**Answer**: Yes ✅  
- Kafka **4.0 (2024)** → ZooKeeper fully removed.  
- All clusters must run in **KRaft mode**.  

---

# ✅ Quick Recap (KRaft-level)
- **KRaft = Kafka’s built-in Raft-based consensus for metadata**.  
- Removes **ZooKeeper dependency**.  
- Metadata stored as a log (`__cluster_metadata`).  
- **Controller quorum** replaces ZooKeeper quorum.  
- Production-ready in **Kafka 3.3+**, mandatory in **Kafka 4.0**.  
