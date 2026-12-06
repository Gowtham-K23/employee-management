
# 1. Base image
FROM eclipse-temurin:21-jre

# 2. Working directory
WORKDIR /app

# 3. Copy JAR from target folder
COPY target/employee-management-system-1.0-SNAPSHOT.jar app.jar

# 4. Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
