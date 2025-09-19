---
# 📘 Kafka Key Terms Explained with Examples

---

## 1. Broker
- **Definition**: A Kafka server that stores and serves messages.  
- **Analogy**: Like a **post office branch** storing letters (messages).  
- **Example**: A 3-broker cluster distributes data across all brokers.  

---

## 2. Cluster
- **Definition**: A group of Kafka brokers working together.  
- **Analogy**: A **network of post offices** ensuring safe message delivery.  
- **Example**: A 5-broker cluster can handle higher traffic than one broker.  

---

## 3. Topic
- **Definition**: A category/feed where messages are published.  
- **Analogy**: Like **mail categories** (“Bills”, “Bank Letters”).  
- **Example**: Topics: `orders`, `payments`, `shipments`.  

---

## 4. Partition
- **Definition**: A topic split into partitions for parallelism.  
- **Analogy**: A **bookshelf with sections** storing ordered books.  
- **Example**: `orders` topic with 3 partitions → messages split across 3 logs.  

---

## 5. Offset
- **Definition**: Unique ID for a message within a partition.  
- **Analogy**: Like a **page number** in a book.  
- **Example**: Offset 15 → the 15th message in a partition.  

---

## 6. Producer
- **Definition**: Application that publishes messages to Kafka.  
- **Analogy**: A **person posting letters** into a mailbox.  
- **Example**: E-commerce app produces `order-created` events.  

---

## 7. Consumer
- **Definition**: Application that reads messages from Kafka.  
- **Analogy**: A **person collecting letters** from a mailbox.  
- **Example**: Shipping service consumes `order-created` messages.  

---

## 8. Consumer Group
- **Definition**: A set of consumers working together on a topic.  
- **Analogy**: A **team of clerks**, each handling some letters.  
- **Example**: 4 partitions, 2 consumers → each handles 2 partitions.  

---

## 9. Leader Partition
- **Definition**: The main replica handling reads/writes.  
- **Analogy**: A **team leader** managing distribution.  
- **Example**: Partition 1’s leader is on Broker 2.  

---

## 10. Follower Partition
- **Definition**: Replica of the leader partition (for fault tolerance).  
- **Analogy**: **Backup clerks** keeping copies.  
- **Example**: Partition 1 leader = Broker 2, follower = Broker 3.  

---

## 11. ISR (In-Sync Replica)
- **Definition**: Replicas fully caught up with the leader.  
- **Analogy**: Clerks with the same **updated files** as the leader.  
- **Example**: Replication factor=3 → ISR includes Broker 1, 2, 3.  

---

## 12. Replication Factor
- **Definition**: Number of partition copies across brokers.  
- **Analogy**: **Photocopies of files** kept in different offices.  
- **Example**: Replication factor=3 → each message stored on 3 brokers.  

---

## 13. ZooKeeper / KRaft
- **Definition**: Cluster coordination system.  
- **Analogy**: A **head office** assigning brokers.  
- **Example**: If a broker crashes, ZooKeeper/KRaft reassigns a leader.  

---

## 14. Log
- **Definition**: File where Kafka stores messages.  
- **Analogy**: A **diary** where entries are appended.  
- **Example**: Partition logs → order 101 created, order 102 created.  

---

## 15. Record / Message
- **Definition**: Smallest unit of data (key, value, timestamp).  
- **Analogy**: A **single letter**.  
- **Example**: `{key=orderId:101, value="order created", ts=2025-09-19}`  

---

## 16. Retention
- **Definition**: Duration Kafka keeps messages.  
- **Analogy**: A **library archiving books** after 7 days.  
- **Example**: Retention=7 days → old messages deleted after 7 days.  

---

## 17. Rebalancing
- **Definition**: Redistributing partitions when consumers join/leave.  
- **Analogy**: Clerks **redistribute work** if one goes on leave.  
- **Example**: Adding a new consumer → partitions reassigned.  

---

## 18. Producer Acknowledgements (acks)
- **Definition**: Level of confirmation for message durability.  
- **Analogy**:  
  - `acks=0`: Post without receipt.  
  - `acks=1`: Receipt from head clerk.  
  - `acks=all`: Receipts from all clerks.  
- **Example**: Banking system uses `acks=all` for guaranteed delivery.  

---

## 19. Exactly-Once Semantics (EOS)
- **Definition**: Guarantees messages are delivered only once end-to-end.  
- **Analogy**: **Barcode scanning parcels** → never delivered twice.  
- **Example**: Payments processed once → user charged only once.  

---

## 20. Kafka Streams
- **Definition**: Library for real-time data processing.  
- **Analogy**: A **factory line** turning raw letters into reports.  
- **Example**: Transforming clickstreams into live dashboards.  

---

## 21. Kafka Connect
- **Definition**: Framework to integrate Kafka with external systems.  
- **Analogy**: A **bridge** moving parcels between warehouses.  
- **Example**: Stream data MySQL → Kafka → Elasticsearch.  


