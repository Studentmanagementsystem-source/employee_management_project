# Employee Management System - Final (MySQL, JWT Security, Swagger)

This final package includes both services (User Service and Employee Service) updated to:
- Use MySQL via `application-mysql.yml` (replace placeholders with your DB info).
- Secure Employee endpoints with JWT issued by User Service.
- Global exception handling with `@ControllerAdvice`.
- Logging (SLF4J) added to controllers and services.
- Swagger/OpenAPI docs via Springdoc (access at /swagger-ui/index.html).
- JavaDoc comments for public classes.

Build & Run (example):
1. Configure MySQL and update `application-mysql.yml` in each service (username/password/url).
2. Build each service:
   ```
   cd user-service
   ./mvnw clean package
   java -jar target/user-service-1.0.0.jar --spring.profiles.active=mysql
   ```
   ```
   cd employee-service
   ./mvnw clean package
   java -jar target/employee-service-1.0.0.jar --spring.profiles.active=mysql
   ```

Ports:
- user-service: 8081
- employee-service: 8082

Swagger:
- User Service: http://localhost:8081/swagger-ui/index.html
- Employee Service: http://localhost:8082/swagger-ui/index.html

