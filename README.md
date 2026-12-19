# Battleship2 – Batalha Naval

[![Complete CI/CD pipeline](https://github.com/LEI-129880/Battleship2/actions/workflows/completeWorkflow.yaml/badge.svg)](https://github.com/LEI-129880/Battleship2/actions/workflows/completeWorkflow.yaml)
[![Java CI with Maven](https://github.com/LEI-129880/Battleship2/actions/workflows/maven.yml/badge.svg)](https://github.com/LEI-129880/Battleship2/actions/workflows/maven.yml)

Jogo da Batalha Naval (época dos Descobrimentos) desenvolvido na UC de Engenharia de Software do Iscte-IUL (2026/2027).
O projeto inclui o jogo em Java e um servidor REST (Spring Boot) que joga como adversário.

## Grupo

| Número | Nome | GitHub |
|---|---|---|
| 129880 | Pedro Pereira | [LEI-129880](https://github.com/LEI-129880) |
| 129890 | Rafael Balão | [LEI-129890](https://github.com/LEI-129890) |

## Ligações

| O quê | Onde |
|---|---|
| Site do projeto (GitHub Pages) | https://lei-129880.github.io/Battleship2/ |
| Javadoc | https://lei-129880.github.io/Battleship2/apidocs/ |
| Imagem Docker (Docker Hub) | `DOCKERHUB_USER/battleship-game:latest` |
| Versão pública na nuvem | *(a preencher com o URL do SnapDeploy)* |

## Executar com Docker

A imagem é publicada no Docker Hub pela pipeline de CI/CD sempre que há um push para `main`.

```bash
docker pull DOCKERHUB_USER/battleship-game:latest
docker run -d --name battleship -p 8080:8080 DOCKERHUB_USER/battleship-game:latest
```

Depois, abrir http://localhost:8080 para ver o estado do servidor.

Para construir a imagem localmente (na pasta `Battleship2-main`):

```bash
mvn clean package
docker build -t battleship-game:latest .
docker run -d --name battleship -p 8080:8080 battleship-game:latest
```

## Pipeline de CI/CD

O workflow [`completeWorkflow.yaml`](.github/workflows/completeWorkflow.yaml) corre a cada push para `main` e executa, por esta ordem:

1. Checkout do código
2. Verificação das dependências
3. Compilação (`mvn clean compile`)
4. Testes unitários (`mvn test`)
5. Quality Gate no SonarQube Cloud
6. Construção da imagem Docker
7. Publicação da imagem no Docker Hub
8. Atualização da documentação no GitHub Pages (`docs/`)

## Notas do grupo

- Ao dar push dos docs, mesmo após ter selecionado a minha conta da faculdade, o push foi dado com a minha outra conta (RB82006).
- O workflow criado para os testes vai correr em qualquer branch após um push, tal como quando fazemos pull request para a main.
- Vídeos: https://www.youtube.com/watch?v=5Q-_zM7H2uE e https://www.youtube.com/watch?v=kTqWpGXHps4
