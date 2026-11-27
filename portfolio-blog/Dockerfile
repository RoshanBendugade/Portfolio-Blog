
# Build stage
FROM maven:3.9.16-eclipse-temurin-21 AS build

WORKDIR /app

# Configure alternative Maven Central mirror
COPY settings.xml /root/.m2/settings.xml

COPY pom.xml .
COPY src ./src

# Build application
RUN mvn -s /root/.m2/settings.xml \
    -B \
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
