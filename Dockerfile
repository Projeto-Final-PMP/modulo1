FROM amazoncorretto:21-alpine3.21
LABEL MANTAINER="FATEC"

WORKDIR /app

EXPOSE 8080

ARG JAR_FILE=mod01_springboot/target/mod01_springboot-0.0.1.jar

COPY ${JAR_FILE} app.jar

ENTRYPOINT ["java","-jar","app.jar"]
