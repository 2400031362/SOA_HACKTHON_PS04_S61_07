# From Fragmented Hotel Booking to a Scalable Multi-Property Hospitality Platform – PS004

## Team Details
Team: ____________________
Members: ____________________
Course: Service Oriented Architecture
Problem Statement: PS004 – Multi-Property Hospitality Reservation & Management System

## Problem Analysis & Requirement Specification
Hospitality guests frequently compare multiple properties before booking. Fragmented inventory, inconsistent availability and delayed confirmation can create friction. Our proposed system separates major capabilities into independently deployable services exposed through an API Gateway and registered with service discovery.

## Survey Conducted & Common Issue Addressed
Our survey focuses on property comparison, availability, payment confidence and notifications. The key issue to address is fragmented reservation information and uncertainty about real-time availability/confirmation. Insert the team's actual survey statistics and screenshots here.

## DTI Concepts
We created an empathy map from survey findings, a persona from one respondent, and a customer journey map covering discovery through post-booking.

## Architecture & Modules
The architecture contains Eureka Service Discovery, API Gateway, User, Property, Reservation, Payment and Notification services. Each service owns its data and exposes REST APIs.

## Microservices, Data Handling & Integration
- User Service: users and roles
- Property Service: properties, rooms and inventory
- Reservation Service: bookings and reservation lifecycle
- Payment Service: payment records and status
- Notification Service: booking/payment messages
- Gateway: single API entry point
- Discovery: service registration and lookup

## Innovative Ideas
Unified multi-property search, reservation timeline, availability confidence, manager analytics and event-driven notifications are proposed as extensions.

## Outcome
The design aims to improve modularity, scalability, maintainability and the ability to evolve each hospitality capability independently.
