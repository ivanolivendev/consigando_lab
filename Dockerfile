# syntax=docker/dockerfile:1

FROM maven:3.9-eclipse-temurin-21 AS fontes
WORKDIR /projeto
COPY . .

FROM fontes AS build
# O cache guarda as dependências entre um build e outro.
RUN --mount=type=cache,target=/root/.m2 mvn --batch-mode --no-transfer-progress package -DskipTests

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN adduser -S app
COPY --from=build /projeto/bootstrap/target/consigando-lab.jar app.jar
USER app
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
