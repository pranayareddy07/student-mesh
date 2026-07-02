# 🎓 Student Records Integration Sandbox

> A production-structured **Spring Boot REST API** simulating a real-world student records backend system — built with three-tier architecture, persistent MySQL storage, DTO pattern, input validation, and centralized exception handling.

---

## 🛠 Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 25 |
| Framework | Spring Boot 4.1 |
| Database | MySQL |
| ORM | Spring Data JPA + Hibernate |
| Validation | Jakarta Validation |
| API Testing | Postman |
| Build Tool | Maven |
| Version Control | Git & GitHub |

---

## 🏗 Architecture

This project follows a strict **Three-Tier Architecture** separating concerns across layers:

```
src/
└── main/
    └── java/
        └── com/student/student_sandbox/
            ├── controller/      → HTTP request handling (REST layer)
            ├── service/         → Business logic & validation
            ├── repository/      → Database operations via Spring Data JPA
            ├── model/           → JPA entity mapped to MySQL
            ├── dto/             → Request objects decoupled from DB entities
            └── exception/       → Custom exceptions & global error handling
```

---

## 📡 API Endpoints

| Method | Endpoint | Description | Status Code |
|--------|----------|-------------|-------------|
| `POST` | `/students` | Add a new student | `201 Created` |
| `GET` | `/students` | Retrieve all students | `200 OK` |
| `GET` | `/students/{id}` | Retrieve student by ID | `200 OK` |
| `GET` | `/students/search?name=` | Search students by name (case-insensitive) | `200 OK` |
| `PUT` | `/students/{id}?marks=` | Update student marks | `200 OK` |
| `DELETE` | `/students/{id}` | Delete a student | `200 OK` |

---

## 📨 Sample Request & Response

### Add a Student
**POST** `/students`

**Request Body:**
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

### Search by Name
**GET** `/students/search?name=pra`

**Response:**
```json
[
    {
        "id": 1,
        "name": "Pranaya",
        "marks": 85,
        "grade": "A"
    }
]
```

---

## ⚠️ Error Handling

All errors return structured JSON — no raw stack traces exposed to the client.

```json
{
    "timestamp": "2026-07-02T12:00:00.000000",
    "status": 404,
    "error": "Student not found with id: 9"
}
```

| Scenario | HTTP Status |
|----------|-------------|
| Student ID not found | `404 Not Found` |
| Marks out of range (0–100) | `400 Bad Request` |
| Name is empty or blank | `400 Bad Request` |

---

## 📊 Grade Computation

Grades are automatically computed from marks at the entity level:

| Marks Range | Grade |
|-------------|-------|
| 90 – 100 | A+ |
| 75 – 89 | A |
| 60 – 74 | B |
| 45 – 59 | C |
| 0 – 44 | F |

---

## 🚀 How to Run Locally

### Prerequisites
- Java 25
- MySQL
- Maven

### Steps

**1. Clone the repository**
```bash
git clone https://github.com/pranayareddy07/student-mesh.git
cd student-mesh
```

**2. Create the MySQL database**
```sql
CREATE DATABASE student_db;
```

**3. Configure database credentials**

Open `src/main/resources/application.properties` and update:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=root
spring.datasource.password=your_password
```

**4. Run the application**
```bash
./mvnw spring-boot:run
```

**5. API is live at**
```
http://localhost:8080
```

---

## 💡 Key Implementation Highlights

- **DTO Pattern** — `StudentRequest` decouples the API contract from the `Student` entity, preventing internal model exposure and overposting vulnerabilities
- **Centralized Exception Handling** — `@RestControllerAdvice` intercepts all exceptions globally, returning consistent structured JSON error responses
- **Custom JPA Query** — `findByNameContainingIgnoreCase()` enables dynamic name-based filtering without writing raw SQL
- **Jakarta Validation** — `@NotBlank`, `@Min`, `@Max` constraints enforce domain rules at the request layer before data reaches the service
- **Grade Computation** — Derived at the entity level keeping business logic encapsulated and response-ready without extra service calls
- **Auto DDL** — Hibernate auto-creates and updates the `students` table via `spring.jpa.hibernate.ddl-auto=update`

---

## 📁 Project Structure

```
student-sandbox/
├── src/
│   ├── main/
│   │   ├── java/com/student/student_sandbox/
│   │   │   ├── controller/
│   │   │   │   └── StudentController.java
│   │   │   ├── service/
│   │   │   │   └── StudentService.java
│   │   │   ├── repository/
│   │   │   │   └── StudentRepository.java
│   │   │   ├── model/
│   │   │   │   └── Student.java
│   │   │   ├── dto/
│   │   │   │   └── StudentRequest.java
│   │   │   ├── exception/
│   │   │   │   ├── StudentNotFoundException.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   └── StudentSandboxApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```

---

<p align="center">Built with ☕ Java & Spring Boot</p>