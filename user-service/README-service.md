# User Service

Port: 8081

Endpoints:
- POST /users/register  -> register user (body: username, password, email)
- POST /users/login     -> login (body: username, password) -> returns token
- GET  /users/profile   -> demo profile (expects X-USERNAME header in this skeleton)

Notes:
- This demo keeps users in-memory for simplicity. To persist users, replace the UserService implementation with a JPA/repository backed service.
- Update `application-mysql.yml` with your MySQL host, user and password and run with profile 'mysql'.
- Swagger UI: /swagger-ui/index.html
