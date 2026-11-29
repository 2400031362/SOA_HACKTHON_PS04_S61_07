# Local database setup

Create a MySQL database for each service, or use one database with separate tables.

Example:
```sql
CREATE DATABASE hospitality_user;
CREATE DATABASE hospitality_property;
CREATE DATABASE hospitality_reservation;
CREATE DATABASE hospitality_payment;
CREATE DATABASE hospitality_notification;
```

The services use `spring.jpa.hibernate.ddl-auto=update` by default, so tables can be generated from JPA entities during development.
