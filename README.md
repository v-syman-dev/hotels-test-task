# Hotels API (Test Task)

This project is a technical test task.

## Stack

- Java 21
- Maven
- Spring Boot
- Spring Data JPA
- Liquibase
- H2 (default)
- PostgreSQL (optional profile)
- Swagger / OpenAPI (`springdoc`)

## Implemented Features

API prefix for all endpoints: `/property-view`

- `GET /property-view/hotels` - list hotels (short info)
- `GET /property-view/hotels/{id}` - hotel details
- `GET /property-view/search` - search by `name`, `brand`, `city`, `country`, `amenities`
- `POST /property-view/hotels` - create hotel
- `POST /property-view/hotels/{id}/amenities` - add amenities
- `GET /property-view/histogram/{param}` - grouped counts by `brand`, `city`, `country`, `amenities`

## Run Locally (H2)

```bash
mvn spring-boot:run
```

- App URL: `http://localhost:8092`
- H2 console: `http://localhost:8092/h2-console`

## Swagger

- Swagger UI: `http://localhost:8092/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8092/v3/api-docs`

## DB Switching

Default DB is in-memory H2.

### Use PostgreSQL profile

```bash
SPRING_PROFILES_ACTIVE=postgres \
DB_HOST=localhost \
DB_PORT=5432 \
DB_NAME=hotels \
DB_USERNAME=postgres \
DB_PASSWORD=postgres \
mvn spring-boot:run
```

`application.yaml` already contains both configurations:
- default profile -> H2
- `postgres` profile -> PostgreSQL

## Docker

### Build image

```bash
docker build -t hotels-app .
```

### Run app with PostgreSQL via Docker Compose

```bash
docker compose up --build
```

Services from `docker-compose.yml`:
- `app` on port `8092`
- `postgres` on port `5432`

## Tests

```bash
mvn test
```