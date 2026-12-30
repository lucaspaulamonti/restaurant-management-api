# Build stage
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

COPY gradlew settings.gradle build.gradle ./
COPY gradle gradle
COPY src src
# Cache Gradle and dependencies between builds
RUN --mount=type=cache,target=/root/.gradle ./gradlew bootJar --no-daemon

# Runtime stage
FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=build /app/build/libs/*.jar app.jar

# Run as a non-root user
USER 1000

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
