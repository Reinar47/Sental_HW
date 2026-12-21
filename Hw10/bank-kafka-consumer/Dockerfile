FROM gradle:8.10-jdk17 AS build
WORKDIR /app

COPY build.gradle settings.gradle ./

COPY bank-kafka-consumer/build.gradle ./bank-kafka-consumer/
COPY bank-kafka-consumer/src ./bank-kafka-consumer/src

RUN gradle :bank-kafka-consumer:clean :bank-kafka-consumer:bootJar --no-daemon

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

COPY --from=build /app/bank-kafka-consumer/build/libs/*.jar app.jar

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
