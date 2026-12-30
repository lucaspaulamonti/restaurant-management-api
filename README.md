# Restaurant Management API

REST API for managing the users of a restaurant platform, built with Java and Spring Boot.

## Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Technologies](#technologies)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [API Documentation (Swagger)](#api-documentation-swagger)
- [Repository Structure](#repository-structure)
- [Technical Documentation](#technical-documentation)
- [Contributing](#contributing)
- [Team Members](#team-members)
- [License](#license)

## Overview

Restaurant Management API is the backend of a restaurant management system. It currently covers user accounts for customers and restaurant owners, storing their data and addresses in PostgreSQL. The API and the database run together with Docker Compose.

> This project is under active development. Login validates credentials but does not issue a token, and the endpoints do not require authentication yet. Do not expose the API publicly.

## Features

- Create, update, and delete users, each with an address.
- Support two user types: `CUSTOMER` and `RESTAURANT_OWNER`.
- Search users by username, email, or name.
- Validate login credentials.
- Change passwords in a dedicated endpoint, with password strength rules.
- Prevent duplicate usernames and emails.
- Return standardized error responses using Problem Details.

## Technologies

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot 4 | Application framework |
| Spring Data JPA (Hibernate) | Data access |
| PostgreSQL 18 | Database |
| Spring Security Crypto | Password hashing with BCrypt |
| MapStruct and Lombok | Object mapping and boilerplate reduction |
| springdoc-openapi | OpenAPI specification and Swagger UI |
| JUnit | Tests |
| Gradle | Build tool |
| Docker and Docker Compose | Containers |

## Prerequisites

- [Git](https://git-scm.com/downloads)
- [Docker](https://docs.docker.com/get-started/get-docker/) with Docker Compose
- Ports `8080` and `5432` available

Java and Gradle are not required to run the project with Docker. JDK 21 is only needed for [local development](#local-development).

## Getting Started

1. Clone the repository:

   ```bash
   git clone https://github.com/lucaspaulamonti/restaurant-management-api.git
   cd restaurant-management-api
   ```

2. Create the `.env` file and set your own password in it:

   ```bash
   cp .env.example .env
   ```

3. Start the API and the database:

   ```bash
   docker compose up -d --build
   ```

The API is available at `http://localhost:8080`, which redirects to Swagger UI.

### Useful Commands

| Command | Purpose |
|---|---|
| `docker compose up -d --build` | Start everything, rebuilding the image after code changes |
| `docker compose logs -f app` | Follow the application logs |
| `docker compose down` | Stop and remove the containers, keeping the data |
| `docker compose down -v` | Stop and remove the containers **and delete all database data** |

## API Documentation (Swagger)

With the application running, open:

- **Swagger UI:** <http://localhost:8080/swagger-ui/index.html>
- **OpenAPI specification:** <http://localhost:8080/v3/api-docs>

### Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/v1/users` | Create a user with an address |
| `GET` | `/v1/users` | List users, optionally filtered by `username`, `email`, or `name` |
| `GET` | `/v1/users/{id}` | Find a user by ID |
| `PUT` | `/v1/users/{id}` | Replace a user's data and address |
| `PATCH` | `/v1/users/{id}/password` | Change a user's password |
| `DELETE` | `/v1/users/{id}` | Delete a user |
| `POST` | `/v1/auth/login` | Validate a username and password |

The `username` and `email` filters match exactly, while `name` matches partially. Filters can be combined.

### Example

Create a user:

```bash
curl -X POST http://localhost:8080/v1/users \
  -H "Content-Type: application/json" \
  -d '{
    "userType": "CUSTOMER",
    "name": "John Doe",
    "username": "john.doe",
    "email": "john.doe@example.com",
    "password": "violet-kettle-orbit-42",
    "address": {
      "street": "Main Street",
      "number": "123",
      "city": "Springfield",
      "country": "United States"
    }
  }'
```

The `userType` must be `CUSTOMER` or `RESTAURANT_OWNER`.

### Postman

Import both files from the [`postman`](postman) folder and select the **Restaurant Management API - Local** environment. Run the collection in order, because later requests use the user created by the first one.

## Repository Structure

```text
.
├── .github/              # Issue and pull request templates
├── gradle/wrapper/       # Gradle Wrapper
├── postman/              # Postman collection and environment
├── src/
│   ├── main/
│   │   ├── java/         # Application source code
│   │   └── resources/    # Configuration and common passwords list
│   └── test/java/        # Tests
├── .env.example          # Environment variables template
├── build.gradle          # Dependencies and build configuration
├── compose.yaml          # Application and database services
└── Dockerfile            # Application image
```

The source code is organized by layer:

```text
src/main/java/io/github/lucaspaulamonti/restaurantmanagement
├── config       # OpenAPI and password encoder configuration
├── controller   # REST endpoints and their OpenAPI documentation
├── dto          # Request and response objects
├── entity       # JPA entities
├── exception    # Exceptions and global error handling
├── mapper       # Conversion between entities and DTOs
├── repository   # Database access
├── service      # Business rules
└── validator    # Password validation
```

## Technical Documentation

### Configuration

Both Docker Compose and the application read these variables from `.env`:

| Variable | Description | Default |
|---|---|---|
| `DB_USERNAME` | PostgreSQL user | `postgres` |
| `DB_PASSWORD` | PostgreSQL password | `postgres` |

PostgreSQL applies these credentials only when the database volume is first created. Changing them later in `.env` does not update an existing database.

### Local Development

To run the application outside Docker, install JDK 21 and keep only the database in a container:

```bash
docker compose stop app
docker compose up -d postgres
./gradlew bootRun
```

### Running the Tests

The tests load the application context, so the database must be running:

```bash
docker compose up -d postgres
./gradlew test
```

### Password Rules

- At least 15 characters and at most 72 bytes.
- Not a common password, and not equal to the username or email.
- When changing it, different from the current password.

Passwords are stored as BCrypt hashes and never returned by the API.

### Error Responses

Errors handled by the API use the Problem Details format (`application/problem+json`). Validation errors also list the invalid fields:

```json
{
  "title": "Bad Request",
  "status": 400,
  "detail": "Invalid request",
  "errors": [
    { "field": "email", "message": "must be a valid email" }
  ]
}
```

## Contributing

Read the [contributing guide](CONTRIBUTING.md) and the [code of conduct](CODE_OF_CONDUCT.md) before opening a pull request. See also the [accessibility statement](ACCESSIBILITY.md).

To report a vulnerability, follow the [security policy](SECURITY.md) instead of opening a public issue.

## Team Members

| Name | GitHub |
|---|---|
| Lucas de Paula Monti | [@lucaspaulamonti](https://github.com/lucaspaulamonti) |

## License

This project is licensed under the [MIT License](LICENSE).
