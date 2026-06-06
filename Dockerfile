# Etapa de compilación
FROM maven:3.9.9-eclipse-temurin-17 AS builder
WORKDIR /build

COPY pom.xml .
RUN mvn -B -DskipTests dependency:go-offline

COPY src ./src
RUN mvn -B -DskipTests package

# Etapa de ejecución
FROM eclipse-temurin:17-jre-jammy

RUN addgroup --system app && adduser --system --ingroup app app

COPY --from=builder /build/target/*.jar /app/app.jar

WORKDIR /app

EXPOSE 8081
ENV JAVA_OPTS=""

USER app

ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -jar /app/app.jar"]