FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY file-svc/target/*.jar app.jar
EXPOSE 8085
EXPOSE 50052
ENTRYPOINT ["java", "-jar", "app.jar"]
