# Resumen de la preparación – Examen final 1ASI0729 (Desarrollo de Aplicaciones Open Source)

Resumen de la sesión de estudio del 6 y 7 de diciembre de 2026, la noche antes del examen final.

## Qué se sabe del examen

- Es **lo mismo que la PC2 (Spring Boot + DDD), pero con un bounded context adicional**, según dijo el profe.
- Se rinde en una **Mac de la UPC**, con MySQL (usuario `root`).
- El examen final pasado (caso **APU Winery**) pide:
  - Java 26, Spring Boot 4.1 y Spring Data JPA.
  - Paquete raíz `com.<empresa>.platform.u<código>`.
  - Bounded contexts `winery` (WineBatch), `sales` (WineOrder) y `shared` (Metrics). El `shared` debe seguir el del proyecto **learning center platform** del profe.
  - `GET /api/v1/wine-batches` y `POST /api/v1/wine-orders`.
  - ACL entre contextos, un evento `OrderPlacedEvent` y su handler idempotente, transaccional y con optimistic locking.
  - Seeding con `ApplicationReadyEvent`.
  - i18n (EN / ES) según `Accept-Language`, auditoría `createdAt` / `updatedAt`, OpenAPI, JavaDoc con `@author` y README en inglés.
  - Entrega: `eb<NRC>u<código>.zip` sin la carpeta `target/`.
- En el examen **no se permite usar agentes de IA para generar código**, solo el autocompletado de IntelliJ.

## Rúbrica (20 puntos)

| Criterio | Puntos |
|---|---|
| C01 Building y ejecución | 2 |
| C02 Primer endpoint (funciona, persiste, tabla bien nombrada, OpenAPI) | 4 |
| C03 Segundo endpoint | 4 |
| C04 Reglas de negocio | 4 |
| C05 Organización del código | 2 |
| C06 Calidad del código | 3 |
| C07 Nombres en inglés | 1 |

Si la app arranca y ambos endpoints funcionan con algunas validaciones, se llega a **14.5 – 17 puntos**. Lo único que de verdad pone en riesgo el 11 es que la app **no arranque**.

## Contenido del repositorio

| Carpeta | Qué es |
|---|---|
| `01-solucion-apu-winery-v1` | Primera solución del examen pasado (PostgreSQL, con un `shared` propio) |
| `02-solucion-apu-winery-estilo-profe` | Solución con el **`shared` del profe** y su estilo de código, en MySQL. **Esta es la de referencia.** |
| `03-plantilla-practica` | Plantilla con el `shared` del profe y dos bounded contexts vacíos, más `PRACTICA.md` (ejercicio de biblioteca) |

## Plan para el examen (170 min)

1. **Min 0–25:** abre la plantilla, renombra el paquete y el proyecto, dale ▶️ y verifica Swagger. Haz commit.
2. **Min 25–80:** el primer contexto completo con el GET y el seeding. Verifica los datos en Swagger y en MySQL. Commit.
3. **Min 80–130:** el segundo contexto con el POST (201, y 400 con datos malos). Commit.
4. **Min 130–150:** reglas de negocio y ACL (404 y 422). Commit.
5. **Min 150–160:** el evento o el i18n, solo si todo funciona.
6. **Min 160–170:** formatea el código, escribe el README, corre una última vez, haz el zip y entrégalo.

Reglas:
- Haz commit después de cada paso que funcione.
- Si un error lleva más de 10 minutos, coméntalo y sigue.
- Nunca entregues algo que no arranque.

## Orden de los archivos de un bounded context

1. Value objects (records)
2. Aggregate con `reconstitute(...)`
3. Repository (interfaz)
4. Converter
5. `XxxPersistenceEntity`
6. `XxxPersistenceRepository`
7. `XxxPersistenceAssembler`
8. `XxxRepositoryImpl`
9. Commands
10. Queries
11. `XxxCommandService` e `Impl`
12. `XxxQueryService` e `Impl`
13. `ApplicationReadyEventHandler` (seeding)
14. Resources
15. Assemblers REST
16. Controller

Además:
- **ACL:** `interfaces/acl/XxxContextFacade` y `application/acl/XxxContextFacadeImpl` en el contexto consultado, y `application/internal/outboundservices/acl/ExternalXxxService` en el que consulta.
- **Evento:** evento de dominio, luego `onCreated()` en el aggregate, publicado en el `RepositoryImpl`. Se traduce a un `interfaces/events/XxxIntegrationEvent`, y el handler del otro contexto lo escucha.

## Cómo correr el proyecto

### Mac (UPC)
1. Abre IntelliJ IDEA → File → Open y elige la carpeta que tiene el `pom.xml`. Dale clic a "Load Maven project".
2. En File → Project Structure → SDK elige un JDK 25 o mayor.
3. Revisa MySQL con `mysql -u root -p`. La contraseña está en `application-dev.properties`.
4. Dale ▶️ a la clase `...Application`.
5. Abre `http://localhost:8080/swagger-ui/index.html`.
6. Si el puerto está ocupado: `lsof -i :8080` y luego `kill -9 <PID>`.

### Windows
- Los mismos pasos.
- MySQL se inicia desde `services.msc` → MySQL80 → Iniciar.
- Cambia la contraseña en `application-dev.properties` por la de tu PC.

### Atajos de IntelliJ en Mac
- ⌘N: nueva clase
- ⌥Enter: importar o arreglar
- ⌘⌥L: formatear
- ⇧F6: renombrar
- ⌘K: commit

## Errores típicos

| Error | Solución |
|---|---|
| `Access denied for user 'root'` | La contraseña de MySQL está mal |
| `Communications link failure` | MySQL está apagado |
| `release version XX not supported` | Cambia el SDK o `<java.version>` |
| `Port 8080 already in use` | Cierra la otra aplicación |
