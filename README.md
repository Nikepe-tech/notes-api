# Notes API

A minimal CRUD REST API for notes built with **Java 17** and **Spring Boot 3**.
It demonstrates clean layering, validation, pagination, database migrations with **Flyway**,
OpenAPI docs with **springdoc**, and tests.

## Tech Stack
- Java 17, Spring Boot 3 (Web, Validation)
- Spring Data JPA (H2 for dev/tests, PostgreSQL for prod)
- Flyway (database migrations)
- springdoc-openapi (Swagger UI)
- JUnit 5, Mockito
- Docker Compose (optional)

## Endpoints
Base path: `/api/notes`

- `GET /api/notes` — Paged list of notes  
  Query params: `page`, `size`, optional `q`
- `GET /api/notes/{id}` — Get a note by id
- `POST /api/notes` — Create a note  
  Request body:
  ```json
  { "title": "My title", "content": "My content" }
  ```
- `PUT /api/notes/{id}` — Update a note
- `DELETE /api/notes/{id}` — Delete a note

### Swagger UI
`/swagger-ui/index.html` after the app is running.

## Run Locally

```bash
./mvnw test
./mvnw spring-boot:run
```

- Swagger UI: http://localhost:8080/swagger-ui/index.html

### PowerShell Examples

```powershell
# List
Invoke-RestMethod -Uri "http://localhost:8080/api/notes?page=0&size=10"

# Create
Invoke-RestMethod -Method POST -Uri "http://localhost:8080/api/notes" `
  -ContentType "application/json" `
  -Body '{"title":"Test","content":"Hello"}'

# Get by id
Invoke-RestMethod -Uri "http://localhost:8080/api/notes/1"

# Update
Invoke-RestMethod -Method PUT -Uri "http://localhost:8080/api/notes/1" `
  -ContentType "application/json" `
  -Body '{"title":"Updated","content":"Updated content"}'

# Delete
Invoke-RestMethod -Method DELETE -Uri "http://localhost:8080/api/notes/1"
```

## Profiles & DB

- **dev/test**: in-memory H2
- **prod**: PostgreSQL. Configure via environment variables:
    - `SPRING_DATASOURCE_URL=jdbc:postgresql://<host>:5432/notes`
    - `SPRING_DATASOURCE_USERNAME=...`
    - `SPRING_DATASOURCE_PASSWORD=...`

Run with a profile:
```bash
./mvnw -Dspring-boot.run.profiles=dev spring-boot:run
./mvnw -Dspring-boot.run.profiles=prod spring-boot:run
```

## Build

```bash
./mvnw -DskipTests package
```
Artifacts: `target/notes-api-*.jar`

## Docker (optional)

```bash
docker compose up --build
```

## Tests

```bash
./mvnw test
```

## License
MIT
