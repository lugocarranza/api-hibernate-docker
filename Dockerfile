# Cambiamos la imagen obsoleta por una mantenida (Amazon Corretto o Eclipse Temurin)
FROM eclipse-temurin:17-jdk-alpine

# 2. Definir el argumento del archivo JAR basado en tu carpeta 'target'
ARG JAR_FILE=target/playhibernate-0.0.1-SNAPSHOT.jar

# 3. Copiar el archivo al contenedor con un nombre más sencillo
COPY ${JAR_FILE} app_playhibernate.jar

# 4. Exponer el puerto (comúnmente 8080 para Spring Boot)
EXPOSE 8080

# 5. Comando para ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "app_playhibernate.jar"]