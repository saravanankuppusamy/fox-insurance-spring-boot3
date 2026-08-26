# Instructor Guide — 2 Days

## Day 1
### 1. Spring Boot fundamentals (60–75 min)
Run `01-boot-basics`. Start from `pom.xml` and `build.gradle`, then main class, service, controller. Demo `curl http://localhost:8081/api/products`. Build a JAR and run it with `java -jar`.

### 2. JDBC + H2 (60 min)
Run `02-jdbc-database`. Open H2 console; inspect `POLICY`. Trace Controller → DAO → JdbcTemplate → H2. Change a SQL column name temporarily to trigger an exception and discuss Spring data-access exception translation; restore it afterward.

### 3. JPA + Spring Data (75 min)
Run `03-jpa-spring-data`. Compare JDBC DAO code with `JpaRepository`. Call `/api/policies?type=AUTO` and `/api/policies/affordable?max=1000`. Turn on SQL logging and relate generated SQL to repository methods.

### 4. Liquibase (60 min)
Run `04-liquibase --spring.liquibase.contexts=demo` (or pass the equivalent application argument). Explain immutable changesets. Inspect `DATABASECHANGELOG`; add a new changeset such as `004-add-effective-date.yaml` as a live exercise.

### Day 1 wrap-up (15 min)
Students answer review questions in `STUDENT_LAB_GUIDE.md` and rebuild one module using the opposite build tool.

## Day 2
### 5. REST (90 min)
Run `05-rest-api`. Use `requests.http` or Postman. Demo 200, 201 + Location, 204, 404 and 400 validation. Call `/api/client-demo` to show Java `RestClient`.

### 6. Spring Security (75 min)
Run `06-spring-security`. First call the public endpoint, then protected endpoints without credentials (401), with `agent` (USER), and with `admin` (ADMIN). Explain the filter chain and authorization rules.

### 7. Security integrations (75 min)
Use `07-security-integrations`. Explain when LDAP, SAML, OAuth2/OIDC, and JWT fit. POST `/token?subject=alex&scope=policy.read`, use the token against `/api/policies`, then show an authorization failure against `/api/admin/audit`. Mint an `admin` scope token and retry.

### 8. Integrated Fox Insurance walkthrough (60 min)
Run `08-final-fox-insurance`; open `http://localhost:8080`. Trace request → SecurityFilterChain → Controller → Service → Repository → H2. Show Liquibase startup and persistent file DB.

### Closing challenge (30 min)
Students add a `claims` resource or `effectiveDate` to policy, create a Liquibase changeset, expose REST operations, protect write operations for ADMIN only, and test with Maven or Gradle.
