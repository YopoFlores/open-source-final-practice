# Plantilla de práctica - Final 1ASI0729

Esta plantilla ya trae listo:

- `pom.xml` (Spring Boot 4.1.1, MySQL, Lombok, springdoc, pluralize).
- `application.properties` y `application-dev.properties` (MySQL con `root` / `123Mysql$`, base `platform_db` que se crea sola).
- `shared` **igual al del profe** (learning-center-platform-master): `Result`, `ApplicationError`,
  `AbstractDomainAggregateRoot`, `DomainEventPublisher`, `AuditableAbstractPersistenceEntity`,
  naming strategy, i18n, OpenAPI y `GlobalExceptionHandler`.
- Dos bounded contexts vacíos (`firstcontext` y `secondcontext`) con todas las carpetas por capa.

## 0. Antes de empezar (Mac)

1. Abre **IntelliJ IDEA**, ve a **File → Open** y elige esta carpeta (la que tiene `pom.xml`). Si sale "Load Maven project", dale clic.
2. En **File → Project Structure → SDK** elige un JDK 25 o mayor.
3. Arriba a la derecha elige **PlatformApplication** y dale al ▶️. Debe arrancar sin errores.
4. Abre `http://localhost:8080/swagger-ui/index.html`. Todavía no tendrá endpoints; eso es normal.
5. Si falla la conexión a MySQL, revisa `src/main/resources/application-dev.properties` (`spring.datasource.password`).
   - Prueba en la terminal: `mysql -u root -p`
   - Si MySQL no está prendido: `brew services start mysql`, o abre "MySQL" en **System Settings**.

En el examen, lo primero es renombrar todo:
- **Paquete:** clic derecho en `company` → Refactor → Rename (por ejemplo `apuwinery`).
- **Contextos:** renombra `firstcontext` y `secondcontext`, por ejemplo a `winery` y `sales`.
- **Proyecto:** cambia `artifactId`, `name` y `description` en el `pom.xml` y el nombre de la base en `application-dev.properties`.

## 1. Ejercicio de práctica (90 min)

**Caso: Biblioteca.** Bounded context `catalog` (aggregate `Book`) y bounded context `lending` (aggregate `Loan`).

**Book** (`catalog`): `id`, `isbn` (record `Isbn`, formato `ISBN-XXXXXXXXXX`, 10 dígitos), `title`, `availableCopies`
(1 a 50), `lastLoanId`. Tiene `availabilityStatus` **calculado** (no se persiste):
`AVAILABLE` si `availableCopies > 0`, si no `UNAVAILABLE`.

**Loan** (`lending`): `id`, `bookId` (record `BookId`), `studentCode` (formato `u` + 9 dígitos),
`loanType` (enum `REGULAR`, `EXPRESS`), `loanedAt` (String `yyyy-MM-dd HH:mm:ss`, no futuro).

**Reglas**
1. Seeding con `ApplicationReadyEvent`: 3 libros iniciales.
2. `GET /api/v1/books` devuelve todos los libros (sin `createdAt`/`updatedAt`).
3. `POST /api/v1/loans` crea un préstamo y devuelve 201. Antes, por **ACL**, valida que el libro exista (404)
   y que esté `AVAILABLE` (422).
4. Al crear el préstamo se emite `LoanCreatedEvent`. El handler en `catalog` resta 1 a `availableCopies` y guarda `lastLoanId`.
   Debe ser idempotente: si `lastLoanId` ya es ese préstamo, no hace nada.
5. Los errores se devuelven en inglés o español según `Accept-Language`.

## 2. Orden recomendado (el mismo para el examen)

| Paso | Qué hacer | Archivos (copia el patrón del zip `eb7737u202412124`) |
|------|-----------|------------------------------------------------------|
| 1 | Correr la plantilla | — |
| 2 | Dominio del 1er contexto | value objects (records), aggregate con `reconstitute(...)`, repository (interface) |
| 3 | Persistencia | converter, `XxxPersistenceEntity` (`@Entity`, `@Table`), `XxxPersistenceRepository`, `XxxPersistenceAssembler`, `XxxRepositoryImpl` |
| 4 | Aplicación | commands, queries, `XxxCommandService` + `Impl`, `XxxQueryService` + `Impl`, `ApplicationReadyEventHandler` (seeding) |
| 5 | REST | `XxxResource`, `XxxResourceFromEntityAssembler`, controller con GET. **Corre y prueba** |
| 6 | 2do contexto | lo mismo de los pasos 2 a 5, pero con POST y `CreateXxxCommandFromResourceAssembler`. **Corre y prueba** |
| 7 | ACL | `interfaces/acl/XxxContextFacade` + `application/acl/XxxContextFacadeImpl` (1er contexto); `application/internal/outboundservices/acl/ExternalXxxService` (2do contexto) |
| 8 | Evento | `domain/model/events/XxxEvent` + `onCreated()` en el aggregate + publicar en el `RepositoryImpl`; `interfaces/events/XxxIntegrationEvent`; handler que traduce; handler en el 1er contexto |
| 9 | i18n + JavaDoc + README | `messages_*.properties`, `@author`, README en inglés |
| 10 | Entrega | borra `target/`, haz el zip `eb<NRC>u<codigo>.zip` |

Haz **commit después de cada paso**.
