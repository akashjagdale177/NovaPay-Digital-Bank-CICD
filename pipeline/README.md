# NovaPay Banking API

Demo application for the NovaPay DevSecOps assessment.

## Technology

- Java 21
- Spring Boot 3
- Maven
- JUnit 5
- JaCoCo
- Docker

## Run locally

```bash
cd pipeline
mvn spring-boot:run
```

## API endpoints

### Health

GET http://localhost:8080/actuator/health

### Account balance

GET http://localhost:8080/api/v1/accounts/1001/balance

### Transfer

POST http://localhost:8080/api/v1/transfers

Request:

```json
{
  "fromAccountId": "1001",
  "toAccountId": "1002",
  "amount": 1000.00
}
```

## Run tests

```bash
mvn clean verify
```

## Coverage report

After a successful Maven verify:

`target/site/jacoco/index.html`

## Important limitation

This is an assessment demo. Account data is stored in memory.
It is not connected to PostgreSQL and must not be used for real
financial transactions or production banking.
