# Stage 1: Build and test the Spring Boot application
FROM maven:3.9.11-eclipse-temurin-21 AS build

WORKDIR /app

# Copy Maven configuration first for better layer caching
COPY pom.xml .

# Copy application source code
COPY src ./src

# Compile, run tests and package the application
RUN mvn -B clean verify

# Stage 2: Lightweight runtime image
FROM eclipse-temurin:21-jre

WORKDIR /app

# Create a non-root user
RUN groupadd --system spring && useradd --system --uid 10001 --gid spring spring

# Copy executable JAR from build stage
COPY --from=build /app/target/novapay-banking-api-1.0.0.jar app.jar

# Run as non-root user
USER 10001

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]