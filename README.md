```
```
Cake Delight Store - Cloud Native Microservices Platform

# Cake Delight Store - Cloud Native Microservices Platform

## Project Overview

This project is a cloud-native microservices e-commerce application for browsing cake catalogs, placing orders, publishing event-driven order notifications via RabbitMQ, submitting item ratings/reviews, and monitoring infrastructure metrics.

It features independent Spring Boot microservices routed through a Spring Cloud API Gateway, MySQL persistence per service domain, Prometheus and Grafana observability, Docker containerization, and Kubernetes manifests for Minikube deployment.

Developed as a Capstone Project for Cloud Native Microservices Engineering.

---

## Features

- **Cake Catalog & Dynamic Search:** Filter cakes by name, category, or price range.
- **Cart & Order Processing:** Real-time shopping cart calculation and order placement.
- **Event-Driven Messaging:** Synchronous order verification and Asynchronous notification delivery powered by RabbitMQ.
- **Batch Reviews & Rating Summaries:** Submit star ratings and customer reviews per cake item.
- **API Gateway Routing:** Unified reverse proxy serving the SPA frontend and routing API requests.
- **Observability:** Metric scraping via Spring Boot Actuator, Prometheus, and Grafana.
- **Containerized & Orchestrated:** Multi-stage Docker builds, Docker Compose, and Kubernetes manifests for Minikube.

---

## Microservices Architecture & Port Mapping

| Service | Port | Description |
| :--- | :--- | :--- |
| **API Gateway** | `8080` | Unified entry point, hosts frontend SPA, routes REST traffic |
| **Cake Catalog Service** | `8081` | Manages cake catalog CRUD operations and filter queries |
| **Order Service** | `8082` | Handles order creation and publishes `OrderPlacedEvent` to RabbitMQ |
| **Rating Service** | `8083` | Stores ratings, reviews, and provides score summaries per cake |
| **Notification Service** | `Internal` | Consumes RabbitMQ events to process order notifications |

---

## Technology Stack

- **Java 17** & **Spring Boot**
- **Spring Cloud Gateway**
- **Spring Data JPA** & **Hibernate**
- **MySQL** (Separate database containers per domain)
- **RabbitMQ** (Message broker)
- **Docker** & **Docker Compose**
- **Kubernetes / Minikube** (`k8s/` manifests)
- **Prometheus** & **Grafana** (Actuator monitoring)
- **Swagger / OpenAPI 3** (API documentation)

---

## Project Structure

```text
cake-delight-microservices/
│
├── api-gateway/
│   ├── src/
│   ├── Dockerfile
│   └── pom.xml
│
├── cakecatalog-microservice/
│   ├── src/
│   ├── Dockerfile
│   └── pom.xml
│
├── order-microservice/
│   ├── src/
│   ├── Dockerfile
│   └── pom.xml
│
├── rating-microservice/
│   ├── src/
│   ├── Dockerfile
│   └── pom.xml
│
├── notification-microservice/
│   ├── src/
│   ├── Dockerfile
│   └── pom.xml
│
├── k8s/
│   ├── deployments
│   ├── services
│   ├── configmaps
│   ├── secrets
│   └── storage
│
├── sql-init/
│
├── monitoring/
│   └── prometheus.yml
│
├── docs/
│   └── architecture.png
│
├── docker-compose.yaml
├── .gitignore
├── .env.example
└── README.md
```
```
                    ┌─────────────────┐
                    │    Frontend     │
                    └────────┬────────┘
                             │
                             ▼
                    ┌─────────────────┐
                    │  API Gateway     │
                    │   :8080          │
                    └───────┬─────────┘
                            │
             ┌──────────────┼───────────────┐
             │              │               │
             ▼              ▼               ▼
       ┌───────────┐  ┌───────────┐  ┌───────────┐
       │ Catalog   │  │   Order   │  │  Rating   │
       │ Service   │  │  Service  │  │  Service  │
       └─────┬─────┘  └─────┬─────┘  └─────┬─────┘
             │              │               │
             ▼              ▼               ▼
          MySQL           MySQL           MySQL
                            │
                            │ RabbitMQ
                            ▼
                     ┌──────────────┐
                     │ Notification │
                     │   Service    │
                     └──────────────┘

                 ┌─────────────────────┐
                 │ Prometheus + Grafana│
                 └─────────────────────┘
```
---
## Kubernetes / Minikube Deployment & Verification

The application includes Kubernetes manifests under the `k8s/` directory and can be deployed locally using **Minikube**.

### Prerequisites

- Docker
- Minikube
- kubectl

### Start Minikube

```
minikube start kubectl get nodes 
```

### Deploy the Application  
  
From the project root:  
```
kubectl apply -f k8s/
```  
  
Check the deployed workloads:  
  
```bash  
kubectl get pods
```  
  
### Kubernetes Components  
  
| Component | Purpose |  
| :--- | :--- |  
| API Gateway | Unified API entry point |  
| Cake Catalog Microservice | Cake catalog operations |  
| Order Microservice | Order processing |  
| Rating Microservice | Ratings and reviews |  
| Notification Microservice | RabbitMQ event consumer |  
| Cake Delight MySQL | Catalog database |  
| Order MySQL | Order database |  
| Rating MySQL | Rating database |  
| RabbitMQ | Asynchronous message broker |  
  
### Verify Pod Status  
  
Use:  
  
```bash  
kubectl get pods
```  
  
During Kubernetes testing, the following workloads were successfully observed in `1/1 Running` state:  
  
```text  
api-gateway  
cakecatalog-microservice  
cakedelight-mysql  
notification-microservice  
order-microservice  
order-mysql  
rabbitmq  
rating-microservice  
rating-mysql  
```

---

## Docker Compose Deployment

To build and start all application containers using Docker Compose, run the following command from the project root:

```bash
docker compose up --build
```

This starts the microservices, MySQL databases, RabbitMQ, Prometheus, and Grafana containers.

---

## Monitoring

### Prometheus target health can be viewed at:
```
http://localhost:9090/targets
```
### Grafana is available at:
```
http://localhost:3000

user: admin

password: admin
```
---


