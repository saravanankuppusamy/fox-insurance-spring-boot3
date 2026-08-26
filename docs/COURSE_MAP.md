# Course-to-demo map

## Lesson 1 — Introduction to Spring Boot
Use `01-boot-basics`. Show starters and build plugins in `pom.xml`/`build.gradle`, `@SpringBootApplication`, embedded server, constructor injection, `@Service`, `@RestController`, project structure, build/package/run.

## Lesson 2 — Spring Boot Database Integration
Use `02-jdbc-database`. Show `JdbcTemplate`, H2 driver, datasource auto-configuration, `schema.sql`, `data.sql`, DAO pattern, and demonstrate a bad SQL statement to discuss `DataAccessException` translation.

## Lesson 3 — Spring Boot JPA
Use `03-jpa-spring-data`. Show `@Entity`, `@Id`, `@GeneratedValue`, `JpaRepository`, inherited CRUD methods, derived method names `findByProductTypeIgnoreCase` and `findByPremiumLessThan`.

## Lesson 4 — Liquibase
Use `04-liquibase`. Walk master changelog → versioned changesets → precondition → context-based seed data → `DATABASECHANGELOG` tracking table.

## Lesson 5 — Introduction to REST
Use `05-rest-api`. Demonstrate resource URLs, JSON, POST/GET/PUT/DELETE, path variables, request bodies, validation, `ResponseEntity`, status codes, Postman/HTTP file, and Spring `RestClient`.

## Lesson 6 — Introduction to Spring Security
Use `06-spring-security`. Compare public, authenticated, and ADMIN endpoints. Show filter chain, Basic/form login, authorization matchers, in-memory users, BCrypt.

## Lesson 7 — Spring Security Integrations
Use `07-security-integrations`. Explain LDAP, SAML, OAuth2/OIDC and JWT. Run the JWT token + resource server lab locally. External LDAP/SAML/OAuth2 login requires an organization-specific identity provider, so configuration templates are provided instead of fabricated credentials.
