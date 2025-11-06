# Imagen base con Java 17
FROM eclipse-temurin:17-jre

# Carpeta de trabajo dentro del contenedor
WORKDIR /app

# Copia el JAR compilado (usa el nombre correcto del jar generado por Maven)
COPY target/customers-microservice-0.0.1-SNAPSHOT.jar app.jar

# Expone el puerto de este microservicio
EXPOSE 8081

# Comando que se ejecuta cuando el contenedor inicia
ENTRYPOINT ["java", "-jar", "app.jar"]
