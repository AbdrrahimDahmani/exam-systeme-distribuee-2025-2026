FROM eclipse-temurin:17-jdk-alpine as build
ENTRYPOINT ["java", "-jar", "app.jar"]
EXPOSE 8761
COPY --from=build /app/discovery-server/target/*.jar app.jar
WORKDIR /app
FROM eclipse-temurin:17-jre-alpine

RUN ./mvnw package -pl discovery-server -am -DskipTests
COPY discovery-server/src discovery-server/src
RUN ./mvnw dependency:go-offline -pl discovery-server -am
COPY discovery-server/ discovery-server/
COPY common-lib/ common-lib/
COPY mvnw pom.xml ./
COPY .mvn/ .mvn
WORKDIR /app

