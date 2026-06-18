FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY site-svc/target/*.jar app.jar
EXPOSE 8084
EXPOSE 50054
ENTRYPOINT ["java", "-jar", "app.jar"]
