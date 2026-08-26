# Fox Insurance — Spring Boot 3 Programming (2-Day Demo Bundle)

Trainer-ready examples aligned to **WA2511 Spring Boot 3 Programming**. The domain is Fox Insurance with Auto, Home, Travel, and Health products.

## Required software
- JDK 17 or newer (examples target Java 17)
- Maven **3.9.9**
- Gradle **8.7**
- Git
- Optional: Postman, VS Code/IntelliJ IDEA

The lesson guide uses Spring Boot **3.4.4** in its Maven/Gradle examples, so the demos intentionally use Spring Boot 3.4.4 as well.

## Repository map
| Folder | Lesson | Main demo |
|---|---|---|
| `01-boot-basics` | 1 | Boot startup, starters, DI, controller, executable JAR |
| `02-jdbc-database` | 2 | DAO + JdbcTemplate + H2 |
| `03-jpa-spring-data` | 3 | JPA entity + Spring Data repositories/derived queries |
| `04-liquibase` | 4 | Schema migration, changelogs, preconditions |
| `05-rest-api` | 5 | REST CRUD + JSON + ResponseEntity + RestClient |
| `06-spring-security` | 6 | Filter chain, Basic/form login, roles, UserDetailsService |
| `07-security-integrations` | 7 | LDAP/SAML/OAuth2 notes + runnable JWT resource server |
| `08-final-fox-insurance` | Integration | JPA + Liquibase + REST + Security + simple browser UI |

## Run any demo with Maven 3.9.9
```bash
cd 01-boot-basics
mvn clean spring-boot:run
```

## Run any demo with Gradle 8.7
```bash
cd 01-boot-basics
gradle clean bootRun
```

Each module includes **both** `pom.xml` and `build.gradle`. Choose one build tool for a run; the Java source is shared.

## Build executable JAR
Maven: `mvn clean package` → `target/*.jar`  
Gradle: `gradle clean bootJar` → `build/libs/*.jar`

Then: `java -jar <jar-file>`

## Recommended teaching flow
Use `docs/INSTRUCTOR_GUIDE.md` during delivery. Students use `docs/STUDENT_LAB_GUIDE.md` after class. `docs/COURSE_MAP.md` maps lesson-guide topics to exact demos/files.

## Ports
8081 basics, 8082 JDBC, 8083 JPA, 8084 Liquibase, 8085 REST, 8086 Security, 8087 integrations, 8080 final app.
