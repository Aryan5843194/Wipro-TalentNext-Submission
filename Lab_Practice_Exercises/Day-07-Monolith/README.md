# Day 07 - Monolith Architecture

Author: Aryan Singh (2300030048) - Wipro TalentNext Full Stack practice.

## What I did
One single Spring Boot application with four modules as packages:
`student`, `course`, `marks`, `department`. Each module has its own entity,
repository, service and controller, but all run in one process, one deployment
and one database (`studentdb`).

## Architecture
```mermaid
flowchart TD
    Client[Postman / Browser] --> App[College Monolith - one Spring Boot app, port 8080]
    App --> S[student module]
    App --> C[course module]
    App --> M[marks module]
    App --> Dp[department module]
    S --> DB[(MySQL studentdb)]
    C --> DB
    M --> DB
    Dp --> DB
```

## Monolith vs Microservices
| Point | Monolith | Microservices |
|---|---|---|
| Structure | One application, modules are packages | Many small services, each own app |
| Deployment | Deploy everything together | Deploy each service separately |
| Database | Usually one shared database | Each service has its own database |
| Scaling | Scale the whole app | Scale only the busy service |
| Failure | One bug can stop the full app | One service down, others still work |
| Complexity | Simple to build and test | More setup: discovery, gateway, network calls |
| Good for | Small team, starting a project | Large system, many teams |

My understanding: start with a monolith because it is simple. Split into
microservices (Day 08 onwards) when the app and team become big.

## How to run
1. Start MySQL and create the database: `CREATE DATABASE studentdb;`
   (Or keep `createDatabaseIfNotExist=true` in the URL and it is created for you.)
2. Check username/password in `src/main/resources/application.properties`.
3. Run: `mvn spring-boot:run`
4. Test the APIs in Postman (collection is in the `postman/` folder at repo root).

## Expected output
POST /api/students, /api/courses, /api/marks, /api/departments each create a row in the same database.
