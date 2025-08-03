#Cambiado a imagen estándar
#FROM openjdk:17-jdk as builder
#FROM openjdk:17-jdk-alpine as builder
FROM eclipse-temurin:17-jdk as builder

WORKDIR /app/mcsvcursos

COPY ./pom.xml /app
COPY ./mcsvcursos/.mvn ./.mvn
COPY ./mcsvcursos/mvnw .
COPY ./mcsvcursos/pom.xml .

RUN ./mvnw clean package -Dmaven.test.skip  -Dmaven.main.skip -Dspring-boot.repackage.skip && rm -r ./target/
#RUN ./mvnw dependency:go-offline
COPY ./mcsvcursos/src ./src

RUN ./mvnw clean package -DskipTests

#FROM openjdk:17-jdk-alpine
FROM eclipse-temurin:17-jdk

WORKDIR /app
RUN mkdir ./logs
COPY --from=builder /app/mcsvcursos/target/mcsvcursos-0.0.1-SNAPSHOT.jar .
EXPOSE 8001

CMD ["java", "-jar", "./mcsvcursos-0.0.1-SNAPSHOT.jar"]

