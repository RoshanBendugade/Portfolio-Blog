
# Build stage
FROM maven:3.9.16-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

# Build with retry support for temporary HTTP failures
RUN mvn -B \
    -Dmaven.wagon.http.retryHandler.count=5 \
    -Dmaven.test.skip=true \
    package


# Runtime stage
FROM eclipse-temurin:21-jre

WORKDIR /app

RUN useradd --system --uid 1001 appuser

COPY --from=build /app/target/*.jar app.jar

USER appuser

ENV JAVA_OPTS="-XX:MaxRAMPercentage=65 -XX:+UseSerialGC"

EXPOSE 10000

ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -jar app.jar"]
