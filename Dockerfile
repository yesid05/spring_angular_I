FROM eclipse-temurin:17-jre-alpine
COPY ./target/*.jar app.jar
EXPOSE 8080
CMD ["java", "-jar", "app.jar"]