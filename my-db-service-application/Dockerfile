# Use a lightweight Java Runtime Environment (JRE) as the base image
FROM openjdk:17-slim

# Expose the port your microservice runs on (default for Spring Boot is 8080)
EXPOSE 8080

# Define an argument for the JAR file location, assuming a Maven build output
ARG JAR_FILE=target/*.jar

# Copy the JAR file from your host (build context) into the container
COPY ${JAR_FILE} app.jar

# Define the command to run the application when the container starts
ENTRYPOINT ["java", "-jar", "/app.jar"]