FROM eclipse-temurin:17-jdk-alpine as build
WORKDIR /app
COPY .mvn/ .mvn
COPY mvnw pom.xml ./
COPY common-lib/ common-lib/
COPY conference-service/ conference-service/
RUN ./mvnw dependency:go-offline -pl conference-service -am
COPY conference-service/src conference-service/src
RUN ./mvnw package -pl conference-service -am -DskipTests

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/conference-service/target/*.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]

