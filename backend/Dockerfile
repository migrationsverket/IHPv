# --- Steg 1: Byggfas (Builder Stage) ---
FROM maven:3.9.11-eclipse-temurin-17 AS builder

WORKDIR /app

# Kopiera projektets pom.xml och ladda ner beroenden.
COPY pom.xml .
RUN mvn dependency:go-offline

# Kopiera resten av källkoden.
COPY src ./src

# Bygg applikationen och hoppa över tester.
RUN mvn package -DskipTests

# Skapa en tom libs-mapp i byggsteget (eftersom distroless saknar shell/mkdir)
RUN mkdir -p /app/libs


# --- Steg 2: Körfas (Runtime Stage) ---
FROM gcr.io/distroless/java17-debian11:latest

WORKDIR /app

# Kopiera den färdigbyggda JAR-filen och den tomma libs-mappen från byggfasen
COPY --from=builder /app/target/*-exec.jar /app/app.jar
COPY --from=builder /app/libs /app/libs

EXPOSE 8080

# Distroless har 'java' som ENTRYPOINT som standard.
# Vi skickar in argumenten för PropertiesLauncher så allt i /app/libs laddas.
CMD ["-Dloader.path=/app/libs", "-cp", "/app/app.jar", "org.springframework.boot.loader.launch.PropertiesLauncher"]
