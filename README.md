# Secure CRUD App (Spring Boot + Thymeleaf + Spring Security)

Login form built with Thymeleaf and secured CRUD routes for managing employees.

## Task steps implemented
1. Added `spring-boot-starter-security` dependency (`pom.xml`)
2. Custom `UserDetailsService` loading users from the database (`CustomUserDetailsService`)
3. Thymeleaf `login.html` template (plus `register.html`)
4. `SecurityConfig` requires authentication for all CRUD endpoints; delete is ADMIN-only

## Tech stack
Java 17, Spring Boot 3.3, Spring Security 6, Spring Data JPA (Hibernate), Thymeleaf, H2 (MySQL optional), JUnit 5

## Run
```bash
mvn spring-boot:run
```
Open http://localhost:8080

| Username | Password | Role  |
|----------|----------|-------|
| admin    | admin123 | ADMIN (can add/edit/delete) |
| user     | user123  | USER (can add/edit, cannot delete) |

H2 console (dev only): http://localhost:8080/h2-console  (JDBC URL `jdbc:h2:mem:securecrud`, user `sa`, empty password)

## Routes
| Route | Access |
|-------|--------|
| `/login`, `/register` | Public |
| `GET /employees`, `/employees/new`, `/employees/edit/{id}`, `POST /employees/save` | Logged-in users |
| `POST /employees/delete/{id}` | ADMIN only |

## Test
```bash
mvn test
```

## Use MySQL
Uncomment the MySQL dependency in `pom.xml` and the MySQL lines in `application.properties`.
