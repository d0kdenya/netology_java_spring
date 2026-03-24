FROM eclipse-temurin:17-jre-alpine

EXPOSE 8080

ADD target/netology_java_spring-0.0.1-SNAPSHOT.jar myapp.jar

ENTRYPOINT ["java","-jar","/myapp.jar"]