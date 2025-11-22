# DOCKERFILE FOR BACKEND


# Build Stage
FROM maven:3.9.6-eclipse-temurin-17 AS build

# Set working directory inside container
WORKDIR /app

# Copy everything (pom.xml + src folder)
COPY . .

# Build the Spring Boot JAR file
RUN mvn clean package -DskipTests

# Runtime Stage
FROM openjdk:17-jdk-slim

# Set working directory in runtime image
WORKDIR /app

# Copy the packaged JAR from build stage
COPY --from=build /app/target/*.jar app.jar

# Expose backend port
EXPOSE 8082

# Run the Spring Boot app
ENTRYPOINT ["java", "-jar", "app.jar"]


