# Small Java 21 runtime image
FROM eclipse-temurin:21-jre-alpine

# Application directory
WORKDIR /app

# Copy the built jar
COPY target/user-service-0.0.1-SNAPSHOT.jar app.jar

# Expose application port
EXPOSE 8081

# Run application
ENTRYPOINT ["java","-jar","app.jar"]