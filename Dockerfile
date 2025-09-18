FROM eclipse-temurin:24-jdk-alpine

WORKDIR /app

COPY target/*.jar ./app.jar

EXPOSE 8080

ENV NEO4J_host=neo4j
ENV NEO4J_PASS=notverysecret
ENV NEO4J_USER=neo4j
ENV NEO4J_PORT=7687

CMD ["sh", "-c", "java -jar app.jar"]