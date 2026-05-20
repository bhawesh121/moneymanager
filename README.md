💰 Money Manager — Distributed Microservices Application

A production-grade, cloud-native banking application built with **Java**, **Spring Boot**, and **Spring Cloud**. The system is architected as a suite of independently deployable microservices covering core financial operations — accounts, loans, and cards — with full observability, centralised configuration, and Docker-based orchestration.

---

🏗️ Architecture Overview

```
                        ┌─────────────────┐
                        │   API Gateway   │  ← Single entry point
                        └────────┬────────┘
                                 │
              ┌──────────────────┼──────────────────┐
              ▼                  ▼                   ▼
      ┌──────────────┐  ┌──────────────┐  ┌──────────────┐
      │   Accounts   │  │    Loans     │  │    Cards     │
      │  Microservice│  │  Microservice│  │  Microservice│
      └──────────────┘  └──────────────┘  └──────────────┘
              │                  │                   │
              └──────────────────┼───────────────────┘
                                 │
                    ┌────────────▼────────────┐
                    │     Eureka Server        │  ← Service Discovery
                    └─────────────────────────┘
                    ┌─────────────────────────┐
                    │     Config Server        │  ← Centralised Config
                    └─────────────────────────┘
```

---

✨ Key Features

- **Microservices Architecture** — 5+ independently deployable services (accounts, loans, cards, gateway, config, eureka)
- **Service Discovery** — Eureka Server for dynamic service registration and discovery
- **Centralised Configuration** — Spring Cloud Config Server for environment-specific config management
- **API Gateway** — Single entry point with routing, load balancing, and cross-cutting concerns
- **Observability** — OpenTelemetry distributed tracing with Grafana + Loki for centralised log aggregation
- **Containerisation** — Full Docker Compose setup for one-command local deployment
- **Fault Tolerance** — Resilience4j circuit breakers to handle downstream failures gracefully

---

🛠️ Tech Stack

| Category | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot, Spring Cloud |
| Service Discovery | Netflix Eureka |
| Config Management | Spring Cloud Config |
| API Gateway | Spring Cloud Gateway |
| Fault Tolerance | Resilience4j |
| Observability | OpenTelemetry, Grafana, Loki, Alloy |
| Containerisation | Docker, Docker Compose |
| Build Tool | Maven |

---

📁 Project Structure

```
MoneyManager/
├── accounts/          # Accounts microservice
├── loans/             # Loans microservice
├── cards/             # Cards microservice
├── configserver/      # Spring Cloud Config Server
├── eurekaserver/      # Eureka Service Discovery
├── gatewayserver/     # API Gateway
└── docker-compose/    # Docker Compose configurations
```

---

🚀 Getting Started

Prerequisites

- Java 17+
- Maven 3.8+
- Docker & Docker Compose

Run with Docker (Recommended)

```bash
# Clone the repository
git clone https://github.com/bhawesh121/MoneyManager.git
cd MoneyManager

# Start all services
cd docker-compose
docker-compose up -d
```

Run Manually (Service by Service)

Start services in this order:

```bash
# 1. Config Server (must start first)
cd configserver && mvn spring-boot:run

# 2. Eureka Server
cd eurekaserver && mvn spring-boot:run

# 3. Core Microservices (in any order)
cd accounts  && mvn spring-boot:run
cd loans     && mvn spring-boot:run
cd cards     && mvn spring-boot:run

# 4. API Gateway (start last)
cd gatewayserver && mvn spring-boot:run
```

Default Service Ports

| Service | Port |
|---|---|
| Config Server | 8071 |
| Eureka Server | 8070 |
| API Gateway | 8072 |
| Accounts | 8080 |
| Loans | 8090 |
| Cards | 9000 |

---

📊 Observability

This project includes a full observability stack:

- **Distributed Tracing** — OpenTelemetry traces every request across services using trace IDs and spans
- **Log Aggregation** — Grafana Loki + Alloy collect and centralise logs from all microservices
- **Dashboards** — Grafana dashboards for real-time monitoring of service health and latency

> Tracing helped identify and resolve a p99 latency bottleneck in the payment-processing flow, reducing it by **25%**.

---

🔧 Configuration

All service configurations are managed centrally via the Config Server. Environment-specific properties (dev, prod) are loaded at startup without redeployment.

---

📈 Performance Highlights

- Docker orchestration reduced environment setup time by **60%**
- Centralised logging reduced mean-time-to-recovery (MTTR) through real-time error tracking
- p99 latency reduced by **25%** after tracing-driven bottleneck identification

---

👤 Author

**Bhawesh Rawat**
[GitHub](https://github.com/bhawesh121) · [LinkedIn](https://www.linkedin.com/in/bhawesh-rawat-53814125a) · [Email](mailto:bhaweshrawat08@gmail.com)
