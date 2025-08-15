# GigFinder Backend (Spring Boot)

A starter Spring Boot backend for a Local Job & Gig Finder app with Flyway migrations and JPA entities.

## Quick Start

### 1) Prerequisites
- Java 17+
- Maven 3.9+
- PostgreSQL 14+ (create a database named `gigfinder`)

### 2) Configure environment (optional)
Defaults are set in `src/main/resources/application.yml`. Override via env vars:

```bash
export DB_URL=jdbc:postgresql://localhost:5432/gigfinder
export DB_USER=postgres
export DB_PASSWORD=postgres
export PORT=8080
```

### 3) Run
```bash
mvn spring-boot:run
```

Flyway will auto-run `V1__init.sql` & `V2__seed_categories.sql`.

## Project Structure
- `model/` — JPA entities
- `model/enums/` — enums for roles/statuses
- `config/SecurityConfig.java` — permissive security to start (tighten later)
- `db/migration/` — Flyway SQL migrations

## Next Steps
- Repositories: `UserRepository`, `WorkerRepository`, `JobRepository`, etc.
- DTOs + Controllers for Auth, Worker Onboarding, Job Posting
- Add JWT auth, OTP service, and file storage (S3/Cloud)
