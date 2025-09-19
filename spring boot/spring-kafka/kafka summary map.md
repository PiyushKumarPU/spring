# Kafka Big Picture – Summary Map

---

## 1. Cluster Core
- **Brokers** = Kafka servers (store partitions).  
- **Topics** = logical categories of data.  
- **Partitions** = unit of parallelism; logs split across brokers.  

---

## 2. Replication & Consistency
- **Replication Factor (RF)** = number of copies of a partition across brokers.  
- **Leader Replica** = handles reads/writes.  
- **Follower Replicas** = copy data from leader.  
- **ISR (In-Sync Replicas)** = replicas fully caught up with leader.  
  - Always includes leader.  
  - Range: `1 ≤ ISR ≤ RF`.  
- Controlled by `min.insync.replicas`.  

---

## 3. Producer Side
- **Flow:** Producer → Topic → Partition  
  (chosen by key, round robin, or custom logic).  

**Delivery Semantics:**
- At-most-once  
- At-least-once  
- Exactly-once  

**Key Configs:**
- `acks` → 0 / 1 / all  
- `enable.idempotence=true` → no duplicates  
- `transactional.id` → atomic writes  

**Optimizations:**
- Batching & Compression = higher throughput  

---

## 4. Consumer Side
- **Consumer** = client that reads from partitions.  
- **Consumer Group** = set of consumers sharing work (1 partition → 1 consumer in group).  
- **Offsets** = track consumer position in partition.  
  - Stored in `__consumer_offsets` (compacted topic).  
  - **Committed offsets** = restart position.  
- **Consumer Lag** = `latest log offset – committed offset`.  

---

## 5. Storage Internals
- **Partition Log** = append-only log on disk.  
- **Log Segments** = partitions split into segment files (rolled by size/time).  
- **Indexes** = offset index & time index for O(1) lookups.  
- **Zero-copy** = direct OS → network transfer (`sendfile`).  
- **Page Cache** = OS-level caching for fast reads/writes.  

---

## 6. Retention & Compaction
- **Retention:** delete old data → `retention.ms` or `retention.bytes`.  
- **Compaction:** keep only the latest record per key (`cleanup.policy=compact`).  
- **Tombstones** = `{key, null}` → marks delete in compacted topics.  

---

## 7. Transactions & EOS
- **Idempotence** = no duplicates per partition.  
- **Transactions** = atomic writes across partitions/topics.  
- **Transaction Coordinator** = broker component managing commits/aborts.  

**Internal Topics:**
- `__transaction_state` = transaction metadata  

**Consumers:**
- `read_committed` → only committed messages  
- `read_uncommitted` → may see aborted data  

---

## 8. ZooKeeper vs KRaft
- **ZooKeeper (legacy):** external metadata store, controller election.  
- **KRaft (new):** Kafka-native Raft quorum, metadata in `__cluster_metadata`.  
- ZooKeeper **fully removed in Kafka 4.0 (2024+)**.  

---

## ✅ Interview Elevator Pitch (Big Picture)

“Kafka is a **distributed log system** where producers append messages into topic partitions stored across brokers.  
Each partition has a leader replica and followers; only **in-sync replicas (ISR)** are safe for writes.  
Consumers read from partitions via **consumer groups**, tracking progress using **offsets** stored in `__consumer_offsets`.  
Storage is **append-only logs split into segments**, with **retention** and **compaction** controlling data lifecycle.  
Producers can ensure **at-least-once** or **exactly-once semantics** using idempotence and transactions, managed by the **transaction coordinator**.  
**ZooKeeper** used to manage metadata but is now replaced by **KRaft**, Kafka’s built-in Raft-based consensus.”  
