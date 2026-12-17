# Project Documentation

## 1. Overview
**Problem:** organisations need one secure place to keep enterprise records.
**Objective:** build a tested, containerised, monitored application.

## 2. Architecture
    Browser -> Nginx (UI, /api proxy) -> Spring Boot -> PostgreSQL
                                             ^
                                        Prometheus

## 3. API (HTTP Basic auth)
| Method | Path | Result |
|---|---|---|
| GET | /api/enterprises | list |
| GET | /api/enterprises/{id} | one record, cached; 404 if missing |
| POST | /api/enterprises | create (name, industry, employees); 201 or 400 |
| DELETE | /api/enterprises/{id} | delete; 204 |

## 4. Database
Table `enterprise`: id, name, industry, employees.

## 5. Features
Input validation, caching, retry on temporary database errors, audit logging, daily count report, health probes, metrics.

## 6. Security
Authenticated API, passwords from environment variables, non-root container. Health and metrics are public, so restrict them in production. Add HTTPS before public hosting. No formal compliance certification is claimed.

## 7. Deployment
Local: Docker Compose. Cluster: push the image, set it in `kubernetes/backend.yaml`, create `ep-secret`, run `kubectl apply -f kubernetes/`.

## 8. Operations
Check `/actuator/health`, then `docker compose logs backend`. Audit entries use the `AUDIT` logger.

## 9. Performance report (fill after measuring)
| Measure | Result |
|---|---|
| Average response time | |
| 95th percentile | |
| Requests per second | |
| Test coverage | |

## 10. Limitations and future work
Single service and single admin user. API gateway, service discovery, config server, roles, database migrations and cloud deployment are not included yet.
