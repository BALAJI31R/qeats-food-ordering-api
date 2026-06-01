# QEats - Food Ordering API

A backend REST API for a food ordering application that helps users discover nearby restaurants based on their location and the current time of day.

## Overview

QEats provides a location-aware restaurant discovery service. It adjusts the search radius based on peak/off-peak hours:

- **Peak hours** (8AM–10AM, 1PM–2PM, 7PM–9PM): 3 km radius
- **Off-peak hours**: 5 km radius

## Tech Stack

- Java 11
- Spring Boot
- Spring Data MongoDB
- Redis (caching)
- Lombok
- ModelMapper
- Swagger (API documentation)
- GeoHash (location-based search)
- Gradle

## Project Structure

```
qeatsbackend/src/main/java/com/crio/qeats/
├── QEatsApplication.java        # Spring Boot entry point
├── controller/
│   └── RestaurantController.java # REST endpoints
├── services/
│   └── RestaurantService.java    # Business logic interface
├── repositoryservices/           # Data access layer
├── repositories/                 # MongoDB repositories
├── models/                       # Domain entities
├── dto/                          # Data transfer objects
├── exchanges/                    # Request/Response objects
└── globals/                      # Constants
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/qeats/v1/restaurants?latitude={lat}&longitude={lng}` | Find nearby open restaurants |

## Architecture

```
Controller → Service → RepositoryService → MongoDB
                                         → Redis (cache)
```

## Build & Run

```bash
# Build the project
./gradlew build

# Run the application
./gradlew bootRun

# Run tests
./gradlew test
```

## Prerequisites

- MongoDB
- Redis

## Author

Balaji R — Crio.Do
