
# ---------- Stage 1: Build the application ----------
FROM maven:3.9.16-eclipse-temurin-21 AS build

WORKDIR /app

# Copy Maven configuration first for better Docker caching
COPY pom.xml .

# Download project dependencies
RUN mvn -B dependency:go-offline

# Copy application source code
COPY src ./src

# Build Spring Boot JAR
RUN mvn -B -Dmaven.test.skip=true package


# ---------- Stage 2: Run the application ----------
FROM eclipse-temurin:21-jre

WORKDIR /app

# Create non-root user
RUN useradd --system --uid 1001 appuser

# Copy generated JAR
COPY --from=build /app/target/*.jar app.jar

USER appuser

# JVM memory optimization
ENV JAVA_OPTS="-XX:MaxRAMPercentage=65 -XX:+UseSerialGC -XX:TieredStopAtLevel=1"

EXPOSE 10000

ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -jar app.jar"]
