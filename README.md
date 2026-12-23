# Course & Student Management REST API

A Java & Spring Boot backend service for managing students, university courses, and course enrollments. Built with a clean 3-layer architecture (`Controller → Service → Repository`), relational JPA modeling, input validation, centralized error handling, pagination, and automated integration tests.

## Tech Stack
- **Java 25** (records, modern Java syntax)
- **Spring Boot 4.2.1** (Spring Web MVC, Spring Data JPA, Jakarta Bean Validation, Spring Boot Actuator)
- **H2 Database** (embedded SQL database with built-in web console, easily swappable to PostgreSQL)
- **Maven Wrapper** (`mvnw` / `mvnw.cmd`)
- **JUnit 5 & MockMvc** for integration testing

## Architecture
- `entity/` — JPA entities (`Student`, `Course`, `Enrollment`) with foreign keys and unique constraints
- `repository/` — Spring Data JPA interfaces for database access, search, and pagination
- `dto/` — Immutable Java `record`s for validated requests, responses, and `PageResponse<T>`
- `service/` — Business logic (duplicate email/code checks, duplicate enrollment checks, course capacity limits)
- `controller/` — REST endpoints returning proper HTTP status codes (`200`, `201`, `204`)
- `exception/` — Global `@RestControllerAdvice` returning structured `400`, `404`, and `409` JSON errors
- `config/` — `DataSeeder` that loads sample data on startup

## Getting Started

### Run the application
```powershell
.\mvnw.cmd spring-boot:run
```
On Linux/macOS:
```bash
./mvnw spring-boot:run
```
The API starts at `http://localhost:8080`.

### Run automated tests
```powershell
.\mvnw.cmd test
```

### Inspect the H2 Database
Open `http://localhost:8080/h2-console` in your browser and connect with:
- **JDBC URL**: `jdbc:h2:mem:coursedb`
- **Username**: `sa`
- **Password**: *(leave empty)*

## API Endpoints

### Health Check
| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/actuator/health` | Application health status (`{"status":"UP"}`) |

### Students
| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/api/students?page=0&size=10&sort=id,asc` | Paginated list of students |
| `GET` | `/api/students/{id}` | Get student by ID |
| `POST` | `/api/students` | Create a new student |
| `PUT` | `/api/students/{id}` | Update a student |
| `DELETE` | `/api/students/{id}` | Delete a student |
| `GET` | `/api/students/{id}/enrollments` | List enrollments for a student |

### Courses
| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/api/courses?search=&page=0&size=10&sort=code,asc` | Paginated & searchable list of courses |
| `GET` | `/api/courses/{id}` | Get course by ID |
| `POST` | `/api/courses` | Create a new course |
| `PUT` | `/api/courses/{id}` | Update a course |
| `DELETE` | `/api/courses/{id}` | Delete a course |
| `GET` | `/api/courses/{id}/enrollments` | List enrollments for a course |

### Enrollments
| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/api/enrollments` | List all enrollments |
| `GET` | `/api/enrollments/{id}` | Get enrollment by ID |
| `POST` | `/api/enrollments` | Enroll a student in a course |
| `PATCH` | `/api/enrollments/{id}` | Update enrollment status or grade |
| `DELETE` | `/api/enrollments/{id}` | Delete an enrollment |

You can test every endpoint directly inside IntelliJ IDEA using [`requests.http`](requests.http).
