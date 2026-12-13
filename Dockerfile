FROM maven:3.9.5-eclipse-temurin-17 AS build
WORKDIR /app
COPY monolith/pom.xml .
COPY monolith/src ./src
COPY monolith/codeStyles ./codeStyles
RUN mvn clean install -DskipTests

FROM eclipse-temurin:17-jdk-jammy AS builder
WORKDIR application
ARG JAR_FILE=target/*.jar
COPY --from=build /app/${JAR_FILE} application.jar
RUN java -Djarmode=layertools -jar application.jar extract

FROM eclipse-temurin:17-jdk-jammy
WORKDIR application
COPY --from=builder application/dependencies/ ./
COPY --from=builder application/snapshot-dependencies/ ./
COPY --from=builder application/spring-boot-loader/ ./
COPY --from=builder application/application/ ./
ENTRYPOINT ["java", "org.springframework.boot.loader.launch.JarLauncher"]
EXPOSE 8080