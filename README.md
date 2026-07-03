# Student Records Integration Sandbox

## Overview

Student Records Integration Sandbox is a backend REST API built with Java and Spring Boot, designed to manage student data through a clean, layered architecture. The project demonstrates a real-world approach to structuring a Spring Boot application — separating routing, business logic, and database operations across distinct layers, with persistent MySQL storage and structured error handling.

This project was originally a console-based Java CRUD application and was migrated to a production-structured REST API to reflect how backend systems are actually built in professional environments.

---

## Tech Stack

- Java 25
- Spring Boot 4.1
- Spring Data JPA
- MySQL
- Hibernate
- Jakarta Validation
- Maven
- Postman
- Git & GitHub

---

## Project Structure

```
src/
└── main/
    └── java/
        └── com/student/student_sandbox/
            ├── controller/      
            ├── service/         
            ├── repository/      
            ├── model/           
            ├── dto/             
            └── exception/       
```

- **controller** — receives HTTP requests and returns responses
- **service** — handles business logic and validation rules
- **repository** — communicates with the MySQL database via Spring Data JPA
- **model** — the Student entity mapped to the database table
- **dto** — StudentRequest object used to accept input without exposing the entity directly
- **exception** — custom exception classes and a global exception handler

---

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/students` | Add a new student |
| GET | `/students` | Get all students |
| GET | `/students/{id}` | Get student by ID |
| GET | `/students/search?name=` | Search students by name |
| PUT | `/students/{id}?marks=` | Update student marks |
| DELETE | `/students/{id}` | Delete a student |

---

## Sample Request

**POST** `/students`

```json
{
    "name": "Pranaya",
    "marks": 85
}
```

**Response:**

```json
{
    "id": 1,
    "name": "Pranaya",
    "marks": 85,
    "grade": "A"
}
```

---

## Error Handling

All errors return a consistent JSON structure instead of exposing raw exception details.

```json
{
    "timestamp": "2026-07-02T12:00:00.000000",
    "status": 404,
    "error": "Student not found with id: 9"
}
```

Handled scenarios:

- Student not found — 404
- Marks outside 0 to 100 range — 400
- Empty or blank name — 400

---

## Grade Computation

Grades are computed automatically from marks at the entity level.

| Marks | Grade |
|-------|-------|
| 90 and above | A+ |
| 75 to 89 | A |
| 60 to 74 | B |
| 45 to 59 | C |
| Below 45 | F |

---

## How to Run Locally

**Prerequisites:** Java 25, MySQL, Maven

1. Clone the repository

```bash
git clone https://github.com/pranayareddy07/student-mesh.git
cd student-mesh
```

2. Create the database

```sql
CREATE DATABASE student_db;
```

3. Update database credentials in `src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=root
spring.datasource.password=your_password
```

4. Run the application

```bash
./mvnw spring-boot:run
```

5. API runs at `http://localhost:8080`

---

## Key Implementation Details

**DTO Pattern** — Input is accepted via a `StudentRequest` DTO rather than the `Student` entity directly. This prevents overposting and keeps the API contract separate from the database model.

**Global Exception Handling** — A single `@RestControllerAdvice` class intercepts all exceptions across the application and returns structured JSON error responses with appropriate HTTP status codes.

**Custom JPA Query** — `findByNameContainingIgnoreCase()` is defined in the repository interface. Spring Data JPA generates the SQL automatically from the method name, enabling case-insensitive name search without writing raw queries.

**Input Validation** — `@NotBlank`, `@Min`, and `@Max` annotations on the DTO enforce domain constraints at the request layer before data reaches the service.

**Auto DDL** — Hibernate creates and updates the `students` table automatically based on the entity definition using `spring.jpa.hibernate.ddl-auto=update`.

---

## Author

Pranaya Byreddy

Last Updated: July 2026