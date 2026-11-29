# PS004 Hospitality - Spring Boot SOA (No Docker)

## Services
| Service | Port |
|---|---:|
| Discovery Server | 8761 |
| API Gateway | 8080 |
| User Service | 8081 |
| Property Service | 8082 |
| Reservation Service | 8083 |
| Payment Service | 8084 |
| Notification Service | 8085 |

## Requirements
- JDK 17+
- Maven 3.9+
- MySQL 8+ installed locally (for business services)
- Eclipse / IntelliJ / VS Code

## Start order
1. Start MySQL locally.
2. Run `DiscoveryServerApplication`.
3. Run `ApiGatewayApplication`.
4. Run each business service application.

## Maven commands
From the root folder:
```bash
mvn clean install
```
To run a single service:
```bash
mvn -pl services/user-service spring-boot:run
```

Update each service's `application.properties` with your local database username/password.
Docker and docker-compose are not required.
