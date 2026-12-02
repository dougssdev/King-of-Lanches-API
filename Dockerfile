FROM eclipse-temurin:17-jdk AS builder
WORKDIR /app

COPY .mvn/ .mvn
COPY mvnw pom.xml ./
RUN sh ./mvnw -B dependency:go-offline

COPY src ./src
RUN sh ./mvnw -B -Dmaven.test.skip=true clean package

FROM eclipse-temurin:17-jre
WORKDIR /app

RUN useradd -r -u 1001 appuser
COPY --from=builder /app/target/kol-*.jar app.jar

USER appuser
EXPOSE 8080

ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75.0", "-jar", "/app/app.jar"]
