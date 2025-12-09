# 📊 Distributed Log Analysis Platform  
### High-performance log ingestion, storage, search & pagination system  
Built with **Spring Boot**, **Apache Cassandra**, **MySQL**, and **REST APIs**

---

## 🚀 Overview

The **Distributed Log Analysis Platform** is a backend system designed to process, store, and query application logs at scale.  
It demonstrates real-world concepts used in organizations like Netflix, Uber, and LinkedIn:

- High-volume log ingestion  
- Partitioned NoSQL storage  
- Time-based clustering  
- Token-based pagination  
- Search & filtering  
- Scalable architecture  

This is a **backend-only project**, perfect for Java backend developer interviews.

---

## 🧰 Tech Stack

| Layer | Technology |
|-------|------------|
| Language | Java 17 |
| Framework | Spring Boot 4 |
| NoSQL Database | Apache Cassandra 5 |
| SQL Database | MySQL 8 |
| ORM | Spring Data JPA |
| Cassandra Client | DataStax Java Driver 4 |
| Build Tool | Maven |
| Other | REST API |

---

## 🏗️ Architecture


Client → REST API → Spring Boot Services
| |
| MySQL (Service Metadata)
↓
Cassandra Cluster (Logs)


### Why Cassandra for logs?
- Optimized for **high write throughput**
- Supports **wide partitions**
- Query by **service**, **timestamp**
- Fast **paging with token-based pagination**
- Horizontal scalability

---

## 📂 Project Structure


---

## 📝 Cassandra Table Schema

```cql
CREATE TABLE log_platform.logs (
    service_name text,
    log_timestamp timestamp,
    log_level text,
    message text,
    metadata map<text, text>,
    PRIMARY KEY (service_name, log_timestamp)
) WITH CLUSTERING ORDER BY (log_timestamp DESC);

Partition Key: service_name

Clustering Key: log_timestamp

Supports efficient range queries and pagination



📥 Log Ingestion API
POST /api/logs
Request Body:

{
  "serviceName": "payment-service",
  "logLevel": "ERROR",
  "message": "Database connection failed",
  "metadata": {
    "host": "node-1",
    "traceId": "abc-123"
  }
}

🔍 Log Search API (Cassandra Pagination)
GET /api/logs/search
Query Parameters:
Name	Type	Example
serviceName	string	payment-service
start	ISO timestamp	2025-01-01T00:00:00Z
end	ISO timestamp	2025-12-31T23:59:59Z
pageSize	int	10
pageState	string (optional)	AAAAEQAA...


GET /api/logs/search?serviceName=test-service&start=2025-01-01T00:00:00Z&end=2025-12-31T23:59:59Z&pageSize=10


Example Request (Page 1)
GET /api/logs/search?serviceName=test-service&start=2025-01-01T00:00:00Z&end=2025-12-31T23:59:59Z&pageSize=10

Example Response:
{
  "logs": [ ... ],
  "nextPageState": "AAAAEAAAABcdT..."
}

Example Request (Page 2)
GET /api/logs/search?serviceName=test-service&start=2025-01-01T00:00:00Z&end=2025-12-31T23:59:59Z&pageSize=10&pageState=AAAAEAAAABcdT...

⚡ Features Implemented
✅ Log ingestion API
✅ Cassandra schema design
✅ Log storage using a composite primary key
✅ High-performance paging using Cassandra paging tokens
✅ REST API for searching logs
✅ MySQL + Cassandra multi-database integration
✅ Sample test logs generator
❌ No frontend (backend only)
🧪 Generate Sample Logs
GET /api/logs/generate?count=50


Output:

Inserted 50 logs for testing.

🔧 Build & Run
Install dependencies
mvn clean install

Run the application
mvn spring-boot:run

💾 Local Setup
Start MySQL (Mac)
brew services start mysql

Start Cassandra (Mac)
brew services start cassandra

Connect to Cassandra
cqlsh

📌 Future Improvements (Roadmap)

Log Level Filtering (INFO/ERROR/DEBUG)

Keyword search (message contains “exception”)

Aggregation per service / per hour

Export logs to CSV & JSON

Kafka ingestion pipeline for real-time streaming

Role-based auth (Spring Security + JWT)

Grafana dashboard integration

🤝 Contributing

PRs are welcome!
Create an issue before submitting large changes.

📜 License

MIT License.

👤 Author

Gokul
DevOps Engineer → Transitioning to Software Developer
GitHub: https://github.com/Gokulviper
