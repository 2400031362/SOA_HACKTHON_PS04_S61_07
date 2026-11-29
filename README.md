# 🏨 PS004 | Hospitality Management System

<div align="center">

### A Microservices-Based Hospitality Management Platform

**Built with Java · Spring Boot · Spring Cloud · MySQL**

[![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.4.5-6DB33F?style=for-the-badge&logo=springboot)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven)](https://maven.apache.org/)
[![Architecture](https://img.shields.io/badge/Architecture-Microservices-blueviolet?style=for-the-badge)]()

</div>

---

## 🌟 Overview

**PS004 Hospitality Management System** is a distributed backend application designed to streamline hospitality operations through a modular microservices architecture.

Developed using Spring Boot and Spring Cloud, the system separates business functionalities into independent services. It uses Netflix Eureka for service discovery, Spring Cloud Gateway for centralized routing, and MySQL for persistent data management.

The architecture promotes modularity, maintainability, scalability, and independent service development.

## ✨ Core Features

| Feature | Description |
|:---|:---|
| 🔍 Service Discovery | Dynamic service registration and discovery using Netflix Eureka |
| 🌐 API Gateway | Centralized routing and access to backend microservices |
| 👤 User Management | User-related REST API operations |
| 🏢 Property Management | Property information, filtering, and search |
| 📅 Reservation Management | Booking and reservation operations |
| 💳 Payment Management | Dedicated payment-related operations |
| 📧 Email Notifications | Booking notification delivery through Gmail SMTP |
| 🗄️ Database Integration | MySQL persistence using Spring Data JPA and Hibernate |

## 🏛️ Architecture

The system follows a distributed microservices architecture in which independent services register with the Eureka Discovery Server.

```text
                       CLIENT
                         |
                         v
                   API GATEWAY
                     :8090
                         |
       +-----------------+------------------+
       |          |            |             |
       v          v            v             v
      USER     PROPERTY    RESERVATION    PAYMENT
    SERVICE    SERVICE      SERVICE       SERVICE
     :8083      :8082        :8087         :8085
       |          |            |             |
       +----------+------------+-------------+
                         |
                    MYSQL DATABASES

                  NOTIFICATION SERVICE
                         :8086
                            |
                            v
                        GMAIL SMTP
                            |
                            v
                      EMAIL DELIVERY

             EUREKA DISCOVERY SERVER :8761
                SERVICE REGISTRATION
```

## 🧩 Microservices

| Service | Port | Responsibility |
|:---|:---:|:---|
| 🔎 Discovery Server | `8761` | Service registration and discovery |
| 🌐 API Gateway | `8090` | Centralized API routing |
| 👤 User Service | `8083` | User management |
| 🏢 Property Service | `8082` | Property management |
| 📅 Reservation Service | `8087` | Booking management |
| 💳 Payment Service | `8085` | Payment operations |
| 📧 Notification Service | `8086` | Email notifications |

**Eureka Dashboard:** http://localhost:8761

## 🛠️ Technology Stack

| Backend | Database | Infrastructure | Tools |
|:---:|:---:|:---:|:---:|
| Java 17 | MySQL 8 | Netflix Eureka | Maven |
| Spring Boot | Spring Data JPA | Spring Cloud Gateway | Git |
| Spring Web | Hibernate | Gmail SMTP | STS |

## 📂 Project Structure

```text
hospitality-system/
│
├── discovery-server/
├── api-gateway/
├── user-service/
├── property-service/
├── reservation-service/
├── payment-service/
├── notification-service/
│
├── pom.xml
└── README.md
```

## 🚀 Getting Started

### Prerequisites

Make sure the following tools are installed:

- Java JDK 17+
- Apache Maven 3.9+
- MySQL Server 8+
- Spring Tool Suite / Eclipse / IntelliJ IDEA
- Git

### 1. Clone Repository

```bash
git clone https://github.com/2400031362/SOA_HACKTHON_PS04_S61_07.git
```

### 2. Navigate to Project

```bash
cd hospitality-system
```

### 3. Configure Environment

Configure your MySQL database connection and the following environment variables:

| Variable | Purpose |
|:---|:---|
| `DB_PASSWORD` | MySQL password |
| `MAIL_USERNAME` | Gmail account |
| `MAIL_PASSWORD` | Gmail App Password |

**Security:** Never commit passwords, API keys, or sensitive credentials to GitHub.

### 4. Build Project

```bash
mvn clean install
```

### 5. Start Services

Start the application components in this order:

1. MySQL Database
2. Discovery Server
3. API Gateway
4. User Service
5. Property Service
6. Reservation Service
7. Payment Service
8. Notification Service

Verify service registration through the Eureka Dashboard.

## 📧 Email Notification

The Notification Service integrates Gmail SMTP to send booking-related email notifications.

**API Endpoint**

```http
POST http://localhost:8086/api/notifications/send-email
```

**Sample Request**

```json
{
  "userId": 101,
  "recipientEmail": "recipient@example.com",
  "message": "Your room booking has been confirmed!"
}
```

**Successful Response**

```json
{
  "channel": "EMAIL",
  "status": "SENT"
}
```

## 🧪 API Testing

API endpoints can be tested using:

- YARC
- Postman
- cURL

# Final testing link
https://aws-hms.lokeshsatti26.workers.dev/
