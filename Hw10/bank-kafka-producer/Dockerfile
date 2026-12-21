FROM gradle:8.10-jdk17 AS build
WORKDIR /app

COPY build.gradle settings.gradle ./

COPY bank-kafka-producer/build.gradle ./bank-kafka-producer/
COPY bank-kafka-producer/src ./bank-kafka-producer/src

RUN gradle :bank-kafka-producer:clean :bank-kafka-producer:bootJar --no-daemon

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

COPY --from=build /app/bank-kafka-producer/build/libs/*.jar app.jar

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
