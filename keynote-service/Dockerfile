FROM eclipse-temurin:17-jdk-alpine as build
WORKDIR /app
COPY .mvn/ .mvn
COPY mvnw pom.xml ./
COPY common-lib/ common-lib/
COPY keynote-service/ keynote-service/
RUN ./mvnw dependency:go-offline -pl keynote-service -am
COPY keynote-service/src keynote-service/src
RUN ./mvnw package -pl keynote-service -am -DskipTests

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/keynote-service/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]

