# Resource Allocation Management System – Backend (No Security)

Spring Boot 3.5, Java 21, Spring Data JPA, MySQL. This version intentionally has **no Spring Security, JWT, password handling, login, or authorization**. It is suitable for learning/testing the business logic only and does not satisfy the assignment's mandatory JWT/role-protection requirement.

## Run
1. Create a MySQL database (or allow `createDatabaseIfNotExist=true`).
2. Update `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` environment variables if needed.
3. Run: `mvn spring-boot:run`

## Endpoints
- `POST /api/users` – create a user (role defaults to USER; pass ADMIN for an admin test account)
- `GET /api/users`
- `POST /api/resources` – create resource
- `GET /api/resources`
- `GET /api/resources/available`
- `GET /api/resources/{id}`
- `POST /api/allocations/request` – body: `{"userId":1,"resourceId":1}`
- `GET /api/allocations`
- `GET /api/allocations/user/{userId}`
- `PUT /api/allocations/{id}/approve` – optional body: `{"comment":"Approved"}`
- `PUT /api/allocations/{id}/reject` – optional body: `{"comment":"Not available"}`

## Important rule
The service locks the resource row during request/approval and checks its current state. A resource transitions from AVAILABLE to ALLOCATED only when an admin approves a request. A second request is blocked while the resource is allocated or already has a pending request.

## Example
Create user: `{"name":"Asha","email":"asha@example.com","role":"USER"}`
Create resource: `{"name":"Projector","description":"Meeting room projector"}`
Request allocation: `{"userId":1,"resourceId":1}`

For production, add authentication, authorization, input ownership checks, and restrict resource creation/approval to ADMIN.
