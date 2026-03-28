FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

COPY target/netology_java_spring-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-Xms256m", "-Xmx768m", "-jar", "app.jar"]