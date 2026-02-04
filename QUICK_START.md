# Patient Search Service - Quick Start Guide

## ✅ Application Successfully Fixed and Running!

### Quick Start (Development Mode with H2)

**Option 1: Using the startup script**
```bash
run-dev.bat
```

**Option 2: Using Maven directly**
```bash
mvn spring-boot:run "-Dspring-boot.run.arguments=--spring.profiles.active=dev"
```

### Access the Application

Once started, the application is available at:

1. **REST API Endpoint:**
   ```
   http://localhost:8080/api/patients/search?lastName=Smith
   ```

2. **Swagger UI (API Documentation):**
   ```
   http://localhost:8080/swagger-ui.html
   ```

3. **H2 Database Console:**
   ```
   http://localhost:8080/h2-console
   ```
   - JDBC URL: `jdbc:h2:mem:healthcare_db`
   - Username: `sa`
   - Password: (leave blank)

4. **Health Check:**
   ```
   http://localhost:8080/api/patients/health
   ```

### Test the API

**Using curl:**
```bash
curl "http://localhost:8080/api/patients/search?lastName=Smith"
```

**Using PowerShell:**
```powershell
Invoke-WebRequest "http://localhost:8080/api/patients/search?lastName=Smith" | Select-Object -ExpandProperty Content
```

**Using a browser:**
```
http://localhost:8080/api/patients/search?lastName=Smith&page=0&size=20
```

### Sample Data

The application comes pre-loaded with 10 patient records:
- John Smith
- Jane Smithson  
- Robert Johnson
- Emily Williams
- Michael Brown
- Sarah Davis
- David Miller
- Lisa Wilson
- James Moore
- Jennifer Taylor

### Configuration Files

**Development Profile (H2 Database):**
- `src/main/resources/application-dev.properties`

**Production Profile (PostgreSQL):**
- `src/main/resources/application.properties`

### Running with PostgreSQL

To use PostgreSQL instead of H2:

1. **Install PostgreSQL** (if not already installed)

2. **Create the database:**
   ```sql
   CREATE DATABASE healthcare_db;
   ```

3. **Update credentials** in `application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/healthcare_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

4. **Initialize database:**
   ```bash
   psql -U postgres -d healthcare_db -f src/main/resources/db/init.sql
   ```

5. **Run without profile** (uses default application.properties):
   ```bash
   mvn spring-boot:run
   ```

### Troubleshooting

**Problem:** Port 8080 already in use
**Solution:** Change the port in `application-dev.properties`:
```properties
server.port=8081
```

**Problem:** Application won't start
**Solution:** Make sure you're using the dev profile:
```bash
mvn spring-boot:run "-Dspring-boot.run.arguments=--spring.profiles.active=dev"
```

**Problem:** Database connection error
**Solution:** Use the dev profile which uses H2 in-memory database (no setup required)

### Build and Test

**Run all tests:**
```bash
mvn clean test
```

**Build JAR file:**
```bash
mvn clean package -DskipTests
```

**Run JAR file:**
```bash
java -jar target/patient-search-1.0.0.jar --spring.profiles.active=dev
```

### What Was Fixed

1. ✅ Added SpringDoc OpenAPI dependency for Swagger documentation
2. ✅ Fixed exception handler for missing request parameters
3. ✅ Created development profile with H2 in-memory database
4. ✅ Added sample data initialization
5. ✅ Configured proper initialization order (JPA before data.sql)
6. ✅ Updated H2 dependency scope to support both dev and test

### API Examples

**Search by last name:**
```
GET /api/patients/search?lastName=Smith
```

**With pagination:**
```
GET /api/patients/search?lastName=Smith&page=0&size=10
```

**Case-insensitive search:**
```
GET /api/patients/search?lastName=smith
GET /api/patients/search?lastName=SMITH
GET /api/patients/search?lastName=SmItH
```
(All return the same results)

**Partial match:**
```
GET /api/patients/search?lastName=Sm
```
(Returns Smith, Smithson, etc.)

### Response Format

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

### Documentation

- Full project documentation: [PROJECT_README.md](PROJECT_README.md)
- Implementation summary: [IMPLEMENTATION_SUMMARY.md](IMPLEMENTATION_SUMMARY.md)
- JIRA ticket details: [SCRUM-5.json](SCRUM-5.json)

---

## 🎉 Ready to Use!

The Patient Search Service is now fully functional and ready for development and testing!
