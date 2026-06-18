FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY logistics-svc/target/*.jar app.jar
EXPOSE 8083
EXPOSE 50053
ENTRYPOINT ["java", "-jar", "app.jar"]
