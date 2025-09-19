# 🦓 ZooKeeper vs ⚡ KRaft in Kafka

| Feature                  | **ZooKeeper (Legacy Mode)**                          | **KRaft (Kafka Raft Mode)**                             |
|---------------------------|------------------------------------------------------|---------------------------------------------------------|
| **Role**                 | External coordination service for Kafka              | Built-in consensus & metadata management in Kafka       |
| **Metadata Storage**      | Stored in ZooKeeper znodes                           | Stored in internal Kafka log (`__cluster_metadata`)     |
| **Leader Election**       | Handled by ZooKeeper                                | Handled by KRaft controller quorum (Raft algorithm)     |
| **Controller**            | Broker elected via ZooKeeper                        | Broker elected via Raft consensus                       |
| **Cluster Types**         | ZooKeeper ensemble + Kafka brokers                  | Kafka brokers only (some act as controllers)            |
| **Scalability**           | Limited at large scale (metadata bottleneck)        | More scalable (metadata stored as logs, replicated)     |
| **Quorum**                | ZooKeeper quorum (N/2+1 nodes)                      | Controller quorum (N/2+1 controllers)                   |
| **Fault Tolerance**       | Dependent on ZooKeeper ensemble health              | Fully internal, Raft ensures consistency & failover     |
| **Deployment Complexity** | Requires separate ZooKeeper cluster                 | Single Kafka cluster (simpler ops)                      |
| **Offset Storage**        | Initially in ZooKeeper (< 0.9), then in Kafka       | Always in Kafka                                         |
| **Migration**             | Not applicable                                      | Supported from Kafka 3.3 → migrate ZooKeeper → KRaft    |
| **Production Readiness**  | Stable until Kafka 3.x                              | Stable from Kafka 3.3+, mandatory in Kafka 4.0          |
| **Latency in Leader Election** | Higher (external coordination overhead)       | Lower (faster Raft elections)                           |
| **Modes**                 | ZooKeeper only                                      | Combined (controllers+brokers) or Dedicated controllers |
| **Status (2025)**         | Deprecated, removed in Kafka 4.0                    | Default & only option                                   |

---

# ✅ Interview One-Liner
**“ZooKeeper was Kafka’s external metadata store and leader election system, but it became a bottleneck at scale.  
KRaft replaced it by embedding Raft consensus inside Kafka, storing metadata in logs, and eliminating external dependencies.  
Since Kafka 4.0, ZooKeeper is fully removed.”**
