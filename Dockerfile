FROM openjdk:17-jdk-slim
WORKDIR  /app
EXPOSE 8082
COPY target/emp-service-1.0.jar app.jar
ENTRYPOINT ["java","-jar","/app/app.jar"]