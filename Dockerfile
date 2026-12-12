FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .
COPY backend/app/pom.xml backend/app/
COPY backend/common/pom.xml backend/common/

COPY backend/app/src backend/app/src
COPY backend/common/src backend/common/src

RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/backend/app/target/dnd-manager-app-1.0-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]