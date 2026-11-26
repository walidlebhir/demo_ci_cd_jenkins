
# build
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app



# cache deps
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .
RUN chmod +x mvnw
RUN ./mvnw -q -DskipTests dependency:go-offline


# build
COPY src src
RUN ./mvnw -q -DskipTests package

# runtime application

FROM eclipse-temurin:17-jre
WORKDIR /app

ENV JAVA_OPTS=""
EXPOSE 8080

# copie du jar (nom issu de pom.xml: ecomerce_demo-0.0.1-SNAPSHOT.jar)
COPY --from=build /app/target/ecomerce_demo-0.0.1-SNAPSHOT.jar app.jar

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
