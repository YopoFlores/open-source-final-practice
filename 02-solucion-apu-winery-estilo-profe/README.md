# APU Winery Terroir Shield Platform

APU Winery Terroir Shield Platform is a RESTful API built on the foundations of Domain-Driven Design (DDD).
It monitors the fermentation of high-altitude wine micro-lots of APU Winery (Curahuasi, Apurimac) and manages
the priority allocation of wine bottles to high-end restaurants.

## Tech Stack

- Language: Java 26
- Framework: Spring Boot 4.1
- Database: MySQL 8+ (database `apu_winery_db`, created automatically)
- Persistence: Spring Data JPA / Hibernate with Snake Case and Pluralized Table Physical Naming Strategy
- API Standards: RFC 9457 Problem Details for HTTP APIs, localized in English (en, en-US) and Spanish (es, es-PE)
- Documentation: SpringDoc OpenAPI (Swagger UI)
- Build Tool: Maven 3.9+

## Project Structure

```
src/main/java/com/apuwinery/platform/u202412124/
├── sales/   # Sales context (WineOrder, OrderPlacedEvent, ACL to winery)
├── winery/  # Winery context (WineBatch, ripening status, data seeding, OrderPlacedEvent handler)
└── shared/  # Shared kernel (Domain base aggregate, Metrics, Result type, ProblemDetail, i18n)
```

Each bounded context follows a 4-layer structure: domain, application, infrastructure and interfaces.

## API Surface

- `POST /api/v1/wine-orders`: Places a wine order for a READY wine batch (201 Created).
- `GET /api/v1/wine-batches`: Retrieves all wine batches with their calculated ripening status (200 OK).

Swagger UI: http://localhost:8080/swagger-ui/index.html

## Running the application

```
mvn clean spring-boot:run
```

Environment variables (optional): `DATABASE_URL`, `DATABASE_PORT`, `DATABASE_NAME`, `DATABASE_USER`,
`DATABASE_PASSWORD`, `PORT`.

## Author

Juan Diego Flores Rios - u202412124
