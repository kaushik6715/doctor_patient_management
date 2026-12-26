# Use Java 17
FROM eclipse-temurin:17-jdk

# Set working directory
WORKDIR /app

# Copy project files
COPY . .

# Expose application port
EXPOSE 8080

# Run Spring Boot application
CMD ["java", "-jar", "target/doctor-patient-management-0.0.1-SNAPSHOT.jar"]
