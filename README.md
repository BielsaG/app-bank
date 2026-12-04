# App Bank

Application bancaire en Spring Boot (Java 21, Gradle) : gestion de clients, de comptes et d'actions, avec authentification JWT et une interface web Thymeleaf.

## Prérequis

- Java 21
- Docker

## Démarrage

```bash
# 1. Cloner le projet
git clone https://github.com/BielsaG/app-bank.git
cd app-bank

# 2. Lancer la base PostgreSQL
docker compose up -d

# 3. Lancer l'application
./gradlew bootRun
```

## Accès

- Interface web : http://localhost:8080
- Documentation API (Swagger) : http://localhost:8080/swagger-ui.html

## Arrêt

```bash
docker compose down
```
