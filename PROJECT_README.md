# Patient Search Service

## SCRUM-5: Implement Patient Search Functionality

A Spring Boot REST API service for searching patient records by last name.

## Features

✅ Search patients by last name (case-insensitive)
✅ Minimum 2 characters required for search
✅ Paginated results (max 50 per page)
✅ Returns: Patient ID, Full Name, DOB, Last Visit Date
✅ PostgreSQL database integration
✅ 80%+ code coverage with comprehensive unit tests
✅ REST API with proper error handling
✅ Performance optimized with database indexing

## Technology Stack

- **Java**: 17
- **Spring Boot**: 3.2.2
- **Database**: PostgreSQL
- **Build Tool**: Maven
- **Testing**: JUnit 5, Mockito, Spring Test
- **Code Coverage**: JaCoCo

## Project Structure

```
patient-search/
├── src/
│   ├── main/
│   │   ├── java/com/healthcare/patientsearch/
│   │   │   ├── PatientSearchApplication.java
│   │   │   ├── controller/
│   │   │   │   └── PatientController.java
│   │   │   ├── service/
│   │   │   │   └── PatientService.java
│   │   │   ├── repository/
│   │   │   │   └── PatientRepository.java
│   │   │   ├── entity/
│   │   │   │   └── Patient.java
│   │   │   ├── dto/
│   │   │   │   ├── PatientDTO.java
│   │   │   │   └── PatientSearchResponse.java
│   │   │   └── exception/
│   │   │       ├── InvalidSearchException.java
│   │   │       ├── ErrorResponse.java
│   │   │       └── GlobalExceptionHandler.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── db/init.sql
│   └── test/
│       ├── java/com/healthcare/patientsearch/
│       │   ├── controller/
│       │   │   └── PatientControllerTest.java
│       │   └── service/
│       │       └── PatientServiceTest.java
│       └── resources/
│           └── application.properties
└── pom.xml
```

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- PostgreSQL 12+

## Database Setup

1. Install PostgreSQL
2. Create database:
   ```sql
   CREATE DATABASE healthcare_db;
   ```
3. Run the initialization script:
   ```bash
   psql -U postgres -d healthcare_db -f src/main/resources/db/init.sql
   ```

## Configuration

Update `src/main/resources/application.properties` with your database credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/healthcare_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

## Build and Run

### Build the project:
```bash
mvn clean install
```

### Run tests:
```bash
mvn test
```

### Check code coverage:
```bash
mvn test jacoco:report
```
Coverage report will be available at: `target/site/jacoco/index.html`

### Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Search Patients
```
GET /api/patients/search?lastName={lastName}&page={page}&size={size}
```

**Parameters:**
- `lastName` (required): Last name to search for (minimum 2 characters)
- `page` (optional, default: 0): Page number (0-indexed)
- `size` (optional, default: 20, max: 50): Number of results per page

**Example Request:**
```bash
curl "http://localhost:8080/api/patients/search?lastName=Smith&page=0&size=20"
```

**Example Response:**
```json
{
  "patients": [
    {
      "patientId": 1,
      "fullName": "John Smith",
      "dateOfBirth": "1980-05-15",
      "lastVisitDate": "2025-12-01",
      "email": "john.smith@email.com",
      "phone": "555-0001"
    }
  ],
  "currentPage": 0,
  "totalPages": 1,
  "totalElements": 1,
  "pageSize": 20,
  "hasNext": false,
  "hasPrevious": false
}
```

### Health Check
```
GET /api/patients/health
```

**Example Request:**
```bash
curl http://localhost:8080/api/patients/health
```

**Response:**
```
Patient Search Service is running
```

## API Documentation

Swagger UI is available at: `http://localhost:8080/swagger-ui.html`

## Testing

The project includes comprehensive unit tests:

- **PatientServiceTest**: Tests for business logic (11 test cases)
- **PatientControllerTest**: Tests for REST endpoints (9 test cases)

Run tests with coverage:
```bash
mvn clean test jacoco:report
```

## Acceptance Criteria (SCRUM-5)

- ✅ Search field accepts minimum 2 characters
- ✅ Results display: Patient ID, Full Name, DOB, Last Visit Date
- ✅ Search is case-insensitive
- ✅ Returns max 50 results with pagination
- ✅ Response time under 500ms (optimized with DB indexing)

## Technical Requirements

- ✅ PatientService.java with searchByLastName() method
- ✅ Unit tests with minimum 80% code coverage
- ✅ Spring Boot REST controller
- ✅ PostgreSQL database connection

## Performance Considerations

- Database indexes on `last_name` column for fast lookups
- Pagination to limit result sets
- Connection pooling with HikariCP
- Efficient JPA queries with selective field fetching

## Error Handling

The API provides proper error responses:

**400 Bad Request** - Invalid search criteria:
```json
{
  "timestamp": "2026-02-04T12:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Last name must be at least 2 characters",
  "path": "/api/patients/search"
}
```

**500 Internal Server Error** - Server errors:
```json
{
  "timestamp": "2026-02-04T12:00:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "An unexpected error occurred. Please try again later.",
  "path": "/api/patients/search"
}
```

## License

Copyright © 2026 Healthcare System
