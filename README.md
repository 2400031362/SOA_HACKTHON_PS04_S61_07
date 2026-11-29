PS004 Hospitality Management System

Microservices-Based Service-Oriented Architecture using Spring Boot

A scalable Hospitality Management System developed using Spring Boot and Microservices Architecture. The application separates core hospitality operations into independent services, enabling modular development, service discovery, centralized API routing, database integration, and email notifications.

Project Overview

The PS004 Hospitality Management System is designed to manage essential hospitality operations through independently deployable microservices.

The system uses a centralized API Gateway to handle incoming client requests and Netflix Eureka for service discovery. Individual services manage specific business responsibilities and communicate within the distributed application architecture.

Key Features

Service Discovery: Dynamic registration and discovery of microservices using Netflix Eureka.

API Gateway: Centralized entry point for routing client requests.

User Management: Handles user-related operations.

Property Management: Supports property information and property search operations.

Reservation Management: Handles booking and reservation operations.

Payment Management: Dedicated service for payment-related operations.

Email Notifications: Sends booking-related email notifications using Gmail SMTP.

Database Integration: Persistent data management using MySQL and Spring Data JPA.

RESTful APIs: Exposes HTTP endpoints for communication between clients and services.

System Architecture

The application follows a distributed microservices architecture.

                 CLIENT APPLICATION
                         |
                         v
                   API GATEWAY
                     :8090
                         |
          +--------------+--------------+
          |              |              |
          v              v              v
      USER SERVICE   PROPERTY       RESERVATION
        :8083         SERVICE         SERVICE
                       :8082           :8087
          |              |              |
          v              v              v
       MySQL           MySQL           MySQL

          +--------------+--------------+
                         |
              +----------+----------+
              |                     |
              v                     v
        PAYMENT SERVICE      NOTIFICATION SERVICE
             :8085                   :8086
                                      |
                                      v
                                  Gmail SMTP
                                      |
                                      v
                                RECIPIENT INBOX

              EUREKA DISCOVERY SERVER
                       :8761
          (Service Registration and Discovery)

Microservices and Port Configuration

Component

Service Port

Responsibility

Discovery Server

8761

Service registration and discovery

API Gateway

8090

Centralized request routing

User Service

8083

User management

Property Service

8082

Property management and search

Reservation Service

8087

Reservation and booking management

Payment Service

8085

Payment-related operations

Notification Service

8086

Email notification management

Service Discovery Dashboard

Once the Discovery Server is running, access the Eureka dashboard:

http://localhost:8761

Registered services can be monitored through the dashboard.

Technology Stack

Category

Technologies

Programming Language

Java 17

Backend Framework

Spring Boot 3.4.5

Microservices Architecture

Spring Boot Microservices

Service Discovery

Netflix Eureka

API Routing

Spring Cloud Gateway

API Development

Spring Web, REST APIs

Persistence

Spring Data JPA, Hibernate

Database

MySQL 8

Build Tool

Apache Maven

Email Integration

Spring Boot Starter Mail, Gmail SMTP

Development Environment

Spring Tool Suite (STS)

Project Structure

hospitality-system/
│
├── discovery-server/
│   └── src/
│
├── api-gateway/
│   └── src/
│
├── user-service/
│   └── src/
│
├── property-service/
│   └── src/
│
├── reservation-service/
│   └── src/
│
├── payment-service/
│   └── src/
│
├── notification-service/
│   └── src/
│
├── pom.xml
└── README.md

Prerequisites

Ensure the following software is installed:

Java Development Kit (JDK) 17 or later

Apache Maven 3.9 or later

MySQL Server 8 or later

Spring Tool Suite (STS), Eclipse, or IntelliJ IDEA

Git

Installation and Setup

1. Clone the Repository

git clone https://github.com/2400031362/SOA_HACKTHON_PS04_S61_07.git

2. Navigate to the Project Directory

cd hospitality-system

3. Configure MySQL

Start your MySQL server and configure the database connection details in the respective service configurations.

Set the required environment variables:

Variable

Description

DB_PASSWORD

MySQL database password

MAIL_USERNAME

Gmail account used for SMTP

MAIL_PASSWORD

Gmail App Password

Do not commit actual passwords, application secrets, or credentials to the repository.

4. Build the Project

From the root directory, execute:

mvn clean install

Running the Application

Start the services in the following order:

Start the MySQL database server.

Start the Discovery Server.

Start the API Gateway.

Start the User Service.

Start the Property Service.

Start the Reservation Service.

Start the Payment Service.

Start the Notification Service.

Ensure that each service starts successfully and registers with the Eureka Discovery Server.

Application URLs

Component

Local URL

Eureka Dashboard

http://localhost:8761

API Gateway

http://localhost:8090

User Service

http://localhost:8083

Property Service

http://localhost:8082

Reservation Service

http://localhost:8087

Payment Service

http://localhost:8085

Notification Service

http://localhost:8086

Email Notification Workflow

The Notification Service integrates with Gmail SMTP to deliver booking-related email notifications.

Workflow:

A notification request is submitted to the Notification Service.

The service processes the recipient email address and message.

Gmail SMTP authenticates the configured email account.

The notification email is delivered to the recipient's inbox.

The notification record is saved in the MySQL database with its delivery status.

Email API endpoint:

POST http://localhost:8086/api/notifications/send-email

Example JSON request:

{
  "userId": 101,
  "recipientEmail": "recipient@example.com",
  "message": "Your room booking has been confirmed!"
}

API Testing

The REST APIs can be tested using tools such as:

YARC

Postman

cURL

Use HTTP methods such as GET, POST, PUT, and DELETE according to the available API endpoints.
