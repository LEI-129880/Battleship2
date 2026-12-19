# Imagem Docker do servidor REST da Batalha Naval (ficha 6).
#
# Antes de construir a imagem é preciso gerar o JAR:
#   mvn clean package
# Depois, na pasta Battleship2-main:
#   docker build -t battleship-game:latest .
#   docker run -d --name battleship -p 8080:8080 battleship-game:latest
# e abrir http://localhost:8080

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# JAR "fat" criado pelo maven-shade-plugin (inclui todas as dependências)
COPY target/BattleshipGamePlayer-2.0.jar app.jar

# Porta em que o servidor Spring Boot fica à escuta
EXPOSE 8080

# Executa o servidor com as asserções ativas
ENTRYPOINT ["java", "-ea", "-jar", "app.jar"]
