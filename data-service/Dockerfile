FROM maven:3.9.6-eclipse-temurin-22 AS build
WORKDIR /build

#=== Build ===
COPY pom.xml pom.xml
RUN mvn dependency:go-offline

COPY src src
RUN mvn clean package -DskipTests

#=== Run ===
FROM eclipse-temurin:22-jre
WORKDIR /app
COPY --from=build /build/target/*.jar /app/data-service.jar
ENTRYPOINT ["java", "-jar", "data-service.jar"]