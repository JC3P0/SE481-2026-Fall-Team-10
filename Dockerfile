# Based on the Dockerfile from SE 481 Lab 5.
# Build the jar first (mvn clean install), then: docker build -t magic8ball .

# Use an official, stable Java runtime environment
FROM eclipse-temurin:25

# Set the working directory inside the container
WORKDIR /app

# Copy the runnable jar built by Maven into the image
# (copied by name: target/ also contains original-magic8ball.jar)
COPY target/magic8ball.jar myapp.jar

# Build label shown in the page footer (Jenkins passes its build number)
ARG APP_BUILD=local
ENV APP_BUILD=${APP_BUILD}

# The Magic 8 Ball web server listens on port 8081
EXPOSE 8081

ENTRYPOINT ["java", "-jar", "myapp.jar"]
