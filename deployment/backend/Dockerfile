FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /workspace
COPY backend/user_manager_ms/pom.xml backend/user_manager_ms/pom.xml
COPY backend/user_manager_ms/src backend/user_manager_ms/src
WORKDIR /workspace/backend/user_manager_ms
RUN mvn -B -DskipTests package

FROM eclipse-temurin:21-jre

WORKDIR /app
COPY --from=build /workspace/backend/user_manager_ms/target/user_manager_ms-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
