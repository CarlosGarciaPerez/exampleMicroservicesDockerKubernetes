#Cambiado a imagen estándar
#FROM openjdk:17-jdk as builder
#FROM openjdk:17-jdk-alpine as builder
FROM eclipse-temurin:17-jdk as builder

WORKDIR /app/mcsvgateway

COPY ./pom.xml /app
COPY ./mcsvgateway/.mvn ./.mvn
COPY ./mcsvgateway/mvnw .
COPY ./mcsvgateway/pom.xml .

#RUN ./mvnw clean package -Dmaven.test.skip  -Dmaven.main.skip -Dspring-boot.repackage.skip && rm -r ./target/
RUN ./mvnw dependency:go-offline
COPY ./mcsvgateway/src ./src

RUN ./mvnw clean package -DskipTests

#FROM openjdk:17-jdk-alpine
FROM eclipse-temurin:17-jdk

WORKDIR /app
RUN mkdir ./logs
COPY --from=builder /app/mcsvgateway/target/mcsvgateway-0.0.1-SNAPSHOT.jar .
EXPOSE 8090

CMD ["java", "-jar", "./mcsvgateway-0.0.1-SNAPSHOT.jar"]

