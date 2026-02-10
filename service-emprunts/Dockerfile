FROM openjdk:17-jdk-slim

WORKDIR /app

COPY target/service-emprunts-1.0.0.jar app.jar

EXPOSE 8082

ENTRYPOINT ["java", "-jar", "app.jar"]
