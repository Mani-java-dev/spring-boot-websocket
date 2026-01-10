FROM eclipse-temurin:17-jre

WORKDIR /app

COPY target/*.jar /app/service.jar

EXPOSE 8080

CMD ["java","-jar","service.jar"]
