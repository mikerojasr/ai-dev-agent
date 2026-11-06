
# ETAPA 1: Compilación con Maven y Java 21
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

# Descargar dependencias
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copiar código fuente
COPY src ./src

# Compilar el proyecto
RUN mvn clean package -DskipTests -B

# ETAPA 2: Ejecución con Java 21
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copiar JAR generado en la etapa anterior
COPY --from=build /app/target/*.jar app.jar

# Puerto utilizado por Render
EXPOSE 8080

# Iniciar Spring Boot
ENTRYPOINT ["java", "-jar", "app.jar"]
