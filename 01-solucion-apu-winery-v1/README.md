# APU Winery Terroir Shield Platform

## Summary

RESTful API for **APU Winery** (Curahuasi, Apurimac) that monitors the fermentation of high-altitude wine
micro-lots and manages the priority allocation of wine bottles to high-end restaurants.

Built with Java 26, Spring Boot 4.1, Spring Data JPA and PostgreSQL, following Domain-Driven Design,
a layered architecture (domain, application, infrastructure, interfaces), CQRS, the Anti-Corruption Layer pattern
and domain events.

## Bounded Contexts

- **winery**: `WineBatch` aggregate, runtime `ripeningStatus` (READY / FERMENTING), data seeding on
  `ApplicationReadyEvent`, idempotent and transactional `OrderPlacedEvent` handler with optimistic locking.
- **sales**: `WineOrder` aggregate. Validates the wine batch through an Anti-Corruption Layer and emits the
  distributed `OrderPlacedEvent`.
- **shared**: base aggregate root, `Metrics` value object, `Result` / `ApplicationError`, auditable persistence
  entity, snake_case pluralized physical naming strategy, i18n, OpenAPI and global exception handling.

## Endpoints

| Method | Path                   | Description                         |
|--------|------------------------|-------------------------------------|
| POST   | `/api/v1/wine-orders`  | Places a wine order (201 Created)   |
| GET    | `/api/v1/wine-batches` | Retrieves all wine batches (200 OK) |

Documentation: `http://localhost:8080/swagger-ui.html`

Localization: send `Accept-Language: en`, `en-US`, `es` or `es-PE`.

### Sample request

```json
POST /api/v1/wine-orders
{
  "wineBatchId": 1,
  "sommelierNotes": "RESERVA EXCLUSIVA: AB12CD34",
  "orderPriority": "CRITICAL",
  "orderedAt": "2026-07-13 10:30:00"
}
```

## Database

PostgreSQL schema `apu_winery_db` (created automatically). Tables: `wine_batches`, `wine_orders`.

## Author

Juan Diego Flores Rios - u202412124
