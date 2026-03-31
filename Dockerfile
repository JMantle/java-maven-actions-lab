FROM eclipse-temurin:17-jre

WORKDIR /app

COPY target/java-maven-actions-lab-0.0.1-SNAPSHOT.jar app.jar

CMD ["java", "-jar", "app.jar"]
