# Student Self-Practice Guide

## Setup check
```bash
java -version
mvn -version      # should show 3.9.9

gradle -version  # should show 8.7
```

## Practice strategy
For every lesson: run the baseline, call the endpoint, locate the annotation/config responsible for the behavior, make one small change, rerun tests/build, then explain the result in your own words.

## Lab 1 — Boot basics
1. Run `01-boot-basics`.
2. Add a new `PET` insurance product.
3. Add `/api/version` returning a small JSON record.
4. Package and run the executable JAR.

## Lab 2 — JDBC
1. Run `02-jdbc-database` and inspect H2.
2. Add `findByProductType` to `PolicyDao` using a parameterized query.
3. Add a controller endpoint using it.
4. Deliberately use a bad table name once; observe the Spring exception, then restore the query.

## Lab 3 — JPA
1. Add `status` to the entity.
2. Create `findByStatusIgnoreCase` in the repository.
3. Compare the amount of data access code to the JDBC lab.

## Lab 4 — Liquibase
1. Add `004-add-effective-date.yaml`.
2. Include it from the master changelog.
3. Restart and inspect `DATABASECHANGELOG`.
4. Never edit a changeset already applied to a shared environment; add a new changeset instead.

## Lab 5 — REST
1. Create, retrieve, update, and delete a policy.
2. Send invalid JSON (`premium: -1`) and note the status.
3. Add PATCH as an optional extension.
4. Use both Postman and `requests.http` if available.

## Lab 6 — Security
1. Compare anonymous, agent, and admin access.
2. Make `/api/admin/report` USER-accessible, test it, then restore ADMIN-only.
3. Add an AGENT-only endpoint.

## Lab 7 — JWT/integrations
1. Generate a token with scope `policy.read`.
2. Decode its header/payload using a JWT inspection tool if your organization permits it; never paste real production tokens into public sites.
3. Call the protected API with Bearer authentication.
4. Compare a token with `policy.read` to one with `admin`.

## Final challenge
In `08-final-fox-insurance`, add an insurance claim with fields `id`, `policyId`, `claimType`, `amount`, `status`. Use Liquibase for schema changes, JPA for persistence, REST for CRUD, and Spring Security so only ADMIN can delete claims.

## Review questions
- What does Spring Boot auto-configuration save you from configuring manually?
- What is the difference between a DAO and a Spring Data repository?
- Why does JPA need an entity identifier?
- Why are database migrations versioned?
- When should POST return 201 Created?
- Authentication vs authorization: what is the difference?
- What role does the Spring Security filter chain play?
- How do SAML and OAuth2 differ at a high level?
- What are the three structural parts of a JWT?
