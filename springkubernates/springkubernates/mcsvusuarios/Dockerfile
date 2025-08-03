#Cambiado a imagen estándar
#FROM openjdk:17-jdk as builder
#FROM openjdk:17-jdk-alpine as builder
FROM eclipse-temurin:17-jdk as builder
ARG MCSV_NAME=mcsvusuarios

WORKDIR /app/$MCSV_NAME

COPY ./pom.xml /app
COPY ./$MCSV_NAME/.mvn ./.mvn
COPY ./$MCSV_NAME/mvnw .
COPY ./$MCSV_NAME/pom.xml .

RUN ./mvnw clean package -Dmaven.test.skip  -Dmaven.main.skip -Dspring-boot.repackage.skip && rm -r ./target/
#RUN ./mvnw dependency:go-offline
COPY ./$MCSV_NAME/src ./src

RUN ./mvnw clean package -DskipTests

#FROM openjdk:17-jdk-alpine
FROM eclipse-temurin:17-jdk

WORKDIR /app
RUN mkdir ./logs

ARG MCSV_NAME=mcsvusuarios
ARG TARGET_FOLDER=/app/$MCSV_NAME/target
COPY --from=builder $TARGET_FOLDER/mcsvusuarios-0.0.1-SNAPSHOT.jar .
ARG PORT_APP=8001
ENV PORT $PORT_APP
EXPOSE $PORT

CMD ["java", "-jar", "./mcsvusuarios-0.0.1-SNAPSHOT.jar"]

