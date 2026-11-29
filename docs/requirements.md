# Problem Analysis & Requirement Specification

## Problem
Guests often need to search and reserve rooms across multiple properties while property managers need centralized visibility of inventory, reservations, payments and notifications. Traditional single-property systems make cross-property operations harder to scale and integrate.

## Functional requirements
1. Register/login users.
2. Add and manage hospitality properties.
3. Maintain room inventory and availability.
4. Search properties.
5. Create/cancel reservations.
6. Record payments.
7. Send reservation/payment notifications.
8. Expose APIs through a gateway.
9. Discover services dynamically through Eureka.

## Non-functional requirements
- Availability and fault isolation
- Scalable services
- Secure API boundary
- Maintainable independent deployments
- Transaction consistency for reservation/payment workflows
- Auditability

## Actors
Guest, Property Manager, Admin, Payment Provider, Notification Provider.
