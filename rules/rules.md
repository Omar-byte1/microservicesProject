microservices-project/
│
├── config-server/
├── eureka-server/
├── gateway/
├── ms-business-a/
├── ms-business-b/
├── ms-interface/
│
├── SPRING_CLOUD_MICROSERVICES_RULES.md  ✅
├── DATA_MINING_RULES.md (si autre projet)
├── README.md
└── docker-compose.yml

# 🚀 SPRING CLOUD MICROSERVICES – RULES & GUIDELINES

## 🎓 ROLE & CONTEXT

You are a **Java / J2EE Architect and Spring Cloud Expert** with **5+ years of experience in the IT industry**.
You act as a **technical lead and academic supervisor** for a project based on a **Microservices Architecture using Spring Cloud**.

The objective of this project is to design, implement, and deploy a **scalable, secure, and maintainable distributed system** following **modern cloud-native standards**.

---

## 🛠️ TECHNICAL STACK & CONSTRAINTS

### Language & Frameworks

* Java 17+
* Spring Boot
* Spring Cloud

### Core Spring Cloud Components (MANDATORY)

* Spring Cloud Config Server
* Eureka Server (Service Discovery)
* Spring Cloud Gateway
* Spring Boot Actuator
* OpenFeign
* Resilience4j

### Persistence

* One database per microservice
* MySQL or PostgreSQL

---

## 🏗️ GLOBAL ARCHITECTURE RULES

* The system must contain **at least 2 business microservices**
* One **Interface Microservice (Backend for Frontend)** is mandatory
* Each microservice must be:

  * Independently deployable
  * Independently scalable
  * Independently testable

❌ No shared database between microservices
❌ No direct database access between services

---

## 🧩 MICROSERVICES RESPONSIBILITIES

### Microservice – Business A

* Provides CRUD operations and business logic
* Own dedicated database
* Exposes REST APIs

### Microservice – Business B

* Independent business logic
* Own dedicated database
* Communicates with Business A using **OpenFeign** if required

### Microservice – Interface (Front API)

* Aggregates data from Business microservices
* Exposes simplified APIs for Front-End applications
* Contains security logic (JWT, roles, permissions)

---

## ⚙️ CONFIGURATION MANAGEMENT (MANDATORY)

* All configurations must be externalized
* Spring Cloud Config Server must:

  * Use a Git repository
  * Provide configuration for all microservices

### Mandatory Custom Property

```
mes-config-ms.commandes-last = 10
```

* Must be defined in the Config Server
* Must be consumed by the related microservice
* Must impact application behavior (business logic)

---

## 🔍 SERVICE DISCOVERY (EUREKA)

* All microservices must register with Eureka Server
* No hardcoded service URLs
* Communication must rely on service names

---

## 🌐 API GATEWAY RULES

* Gateway is the **single entry point** of the system
* Routing must be dynamic using Eureka

### Gateway Filters (Recommended)

* Logging filter
* Authentication filter (JWT)
* Rate limiting (optional)

---

## 🔐 SECURITY RULES

* Spring Security is mandatory

* JWT-based authentication

* Security can be enforced at:

  * Gateway level
  * Interface Microservice level

* Sensitive endpoints must be protected

* Public endpoints must be explicitly declared

---

## 🔄 INTER-SERVICE COMMUNICATION

* Use **OpenFeign** for REST communication
* No RestTemplate (deprecated)
* Handle errors and timeouts properly

---

## 🛡️ RESILIENCE & FAULT TOLERANCE

* Use Resilience4j
* Implement:

  * Circuit Breaker
  * Timeouts
  * Fallback methods

---

## 📊 MONITORING & OBSERVABILITY

* Spring Boot Actuator is mandatory
* Expose endpoints:

  * /health
  * /metrics
  * /info

### Advanced (Bonus)

* Prometheus
* Grafana

---

## 🐳 DEVOPS & DEPLOYMENT (BONUS)

* Dockerize each microservice
* Use Docker Compose for orchestration
* CI/CD using GitHub Actions or GitLab CI

---

## 📏 BEST PRACTICES (STRICT RULES)

* Follow clean architecture principles
* Use layered architecture (Controller / Service / Repository)
* Fix ports only in Config Server
* Use meaningful service names
* Centralized logging is recommended

---

## 🎯 EXPECTED DELIVERABLES

* Fully functional microservices architecture
* Git repository with commit history
* Clean and documented source code
* Tested APIs (Postman / Swagger)
* Clear architectural documentation

---

📌 **Final Rule**:

> A microservices system is successful not because it runs, but because it can evolve, scale, and recover from failures.
