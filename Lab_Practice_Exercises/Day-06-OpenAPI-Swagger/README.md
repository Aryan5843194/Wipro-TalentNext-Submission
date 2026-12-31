# Day 06 - OpenAPI and Swagger

Author: Aryan Singh (2300030048) - Wipro TalentNext Full Stack practice.

## What I did
Same app as Day 05, plus API documentation with springdoc-openapi:
- `OpenApiConfig` bean sets title, description, version and contact.
- `@Tag` on the controller and `@Operation` on every endpoint.
- Swagger UI gives a web page to try every API from the browser.

## How to run
1. Start MySQL and create the database: `CREATE DATABASE studentdb;`
   (Or keep `createDatabaseIfNotExist=true` in the URL and it is created for you.)
2. Check username/password in `src/main/resources/application.properties`.
3. Run: `mvn spring-boot:run`
4. Test the APIs in Postman (collection is in the `postman/` folder at repo root).
5. Open http://localhost:8080/swagger-ui.html

## Expected output
Swagger UI lists "Student API" with all endpoints. Click an endpoint ->
Try it out -> Execute -> response JSON and status code are shown on the page.
Raw OpenAPI JSON is at http://localhost:8080/api-docs.
