FROM eclipse-temurin:17-jre-alpine as runtime
WORKDIR /app

ARG JAR=services/catalog/build/libs/catalog-0.1.0-SNAPSHOT.jar
COPY ${JAR} app.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]

