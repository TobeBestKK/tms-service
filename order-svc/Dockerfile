FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY order-svc/target/*.jar app.jar
EXPOSE 8081
EXPOSE 50051
ENTRYPOINT ["java", "-jar", "app.jar"]
