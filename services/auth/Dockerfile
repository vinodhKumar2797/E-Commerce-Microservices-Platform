FROM eclipse-temurin:17-jre-alpine as runtime
WORKDIR /app

# Expect the JAR to be built to services/auth/build/libs
ARG JAR=services/auth/build/libs/auth-0.1.0-SNAPSHOT.jar
COPY ${JAR} app.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]

