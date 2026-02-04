@echo off
echo Starting Patient Search Service with H2 Database...
echo.
echo The application will be available at:
echo - API: http://localhost:8080/api/patients/search?lastName=Smith
echo - Swagger UI: http://localhost:8080/swagger-ui.html
echo - H2 Console: http://localhost:8080/h2-console
echo.
echo Press Ctrl+C to stop the application
echo.
mvn spring-boot:run "-Dspring-boot.run.arguments=--spring.profiles.active=dev"
