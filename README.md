# Vehicle Tracker API

A REST API for tracking transport vehicles (trains, light rail, buses, ferries) and their positions
over time. Built with Java 17, Spring Boot 3 and PostgreSQL.

This is a portfolio project inspired by real-time vehicle tracking systems used in the rail and
transport industry, such as 4Tel's 4Trak.

## Features

- CRUD endpoints for managing vehicles
- Record and retrieve GPS position history per vehicle
- Latest known position lookup
- Request validation with clear error responses
- OpenAPI / Swagger documentation
- Unit tests with JUnit 5 and Mockito
- Fully containerised with Docker and Docker Compose

## Tech stack

Java 17, Spring Boot 3, Spring Data JPA (Hibernate), Spring Validation, PostgreSQL, Maven, Docker.

## Running with Docker (recommended)

This spins up the API and a PostgreSQL database together.

```bash
docker compose up --build
```

The API will be available at `http://localhost:8080`.
Swagger UI: `http://localhost:8080/swagger-ui.html`

## Running locally without Docker

Requires Java 17 and Maven. Uses an in-memory H2 database, so no external database is needed.

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

H2 console (if needed): `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:vehicle_tracker`)

## Running tests

```bash
mvn test
```

## API overview

| Method | Endpoint                          | Description                        |
|--------|------------------------------------|-------------------------------------|
| GET    | /api/vehicles                     | List all vehicles                  |
| GET    | /api/vehicles/{id}                | Get a single vehicle               |
| POST   | /api/vehicles                     | Create a vehicle                   |
| PUT    | /api/vehicles/{id}                | Update a vehicle                   |
| DELETE | /api/vehicles/{id}                | Delete a vehicle                   |
| POST   | /api/vehicles/{id}/positions      | Record a new position for a vehicle|
| GET    | /api/vehicles/{id}/positions      | Get full position history          |
| GET    | /api/vehicles/{id}/positions/latest | Get the latest known position    |

### Example: create a vehicle

```bash
curl -X POST http://localhost:8080/api/vehicles \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Central Coast 402",
    "registrationNumber": "NR-402",
    "type": "TRAIN",
    "status": "ACTIVE"
  }'
```

### Example: record a position

```bash
curl -X POST http://localhost:8080/api/vehicles/1/positions \
  -H "Content-Type: application/json" \
  -d '{
    "latitude": -32.9283,
    "longitude": 151.7817,
    "speedKmh": 62.5
  }'
```

## Project structure

```
src/main/java/com/fourtel/vehicletracker/
  model/        JPA entities (Vehicle, VehiclePosition, enums)
  repository/   Spring Data JPA repositories
  dto/          Request/response DTOs
  service/      Business logic
  controller/   REST controllers
  exception/    Custom exceptions and a global exception handler
```

## Pairs with

This backend is designed to work with the companion `vehicle-tracker-dashboard` React frontend,
which consumes this API. Run both together (backend on 8080, frontend on 5173) for the full
experience.
