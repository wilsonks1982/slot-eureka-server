FROM maven:3.9.6-eclipse-temurin-21-jammy AS build
WORKDIR /app

COPY  pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

RUN useradd -m springuser && chown -R springuser:springuser /app
USER springuser

COPY --from=build /app/target/*.jar app.jar

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
