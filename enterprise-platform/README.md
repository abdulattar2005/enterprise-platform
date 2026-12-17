# Enterprise Platform
Internship Month 6: Production Ready & Career Launch. By Abdulrahim Attar.

A small full-stack app to manage enterprise records.

**Stack:** Java 17, Spring Boot 3.3, PostgreSQL (H2 for local tests), HTML/JavaScript, Docker, Kubernetes, Prometheus, GitHub Actions.

## Run
    export DB_PASSWORD=pick-one APP_PASSWORD=pick-another
    docker compose up --build

App: http://localhost:3000 (user `admin`), metrics: http://localhost:9090

Without Docker: `cd backend && mvn spring-boot:run` (password `change-me`, API only).

## Test
    mvn -f backend/pom.xml verify

See [project documentation](docs/PROJECT_DOCUMENTATION.md).
