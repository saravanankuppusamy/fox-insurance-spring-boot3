# Lab 08 — Final Fox Insurance Capstone

Integrated Spring Boot 3 capstone with REST, JPA, H2, Liquibase, Spring Security, and a React TypeScript frontend.

## Backend capabilities

- `/api/customers` — Customer CRUD
- `/api/policies` — Policy CRUD
- H2 + Spring Data JPA
- Liquibase schema + seed data
- HTTP Basic security

## Frontend

See [`frontend/README.md`](frontend/README.md).

### Start backend with Maven

```bash
mvn clean spring-boot:run
```

### Or Gradle

```bash
gradle clean bootRun
```

Then in another terminal:

```bash
cd frontend
npm install
npm run dev
```

Open `http://localhost:5173`.

Demo credentials: `agent / agent123` or `admin / admin123`.
