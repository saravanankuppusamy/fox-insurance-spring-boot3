# Architecture diagrams

## Layered application
```mermaid
flowchart LR
  C[Browser / Postman] --> S[Spring Security Filter Chain]
  S --> W[REST Controller]
  W --> SV[Service]
  SV --> R[Repository / DAO]
  R --> DB[(H2 Database)]
  L[Liquibase] --> DB
```

## Dependency injection
```mermaid
flowchart LR
  B[Spring IoC Container] -->|constructs/injects| C[PolicyController]
  B -->|constructs/injects| S[PolicyService]
  B -->|creates proxy| R[PolicyRepository]
  C --> S --> R
```

## JWT flow
```mermaid
sequenceDiagram
  participant U as Client
  participant T as Token Endpoint / Authorization Server Concept
  participant A as Fox API
  U->>T: Request token
  T-->>U: Signed JWT
  U->>A: Authorization: Bearer JWT
  A->>A: Verify signature, expiry, scopes
  A-->>U: Protected resource or 401/403
```
