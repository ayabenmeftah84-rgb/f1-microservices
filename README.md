# 🏎️ F1 Microservices : pilotes et ingénieurs de course

Projet du module « Développement des applications réparties », avec Spring Boot et Spring Cloud.

## Architecture

```mermaid
flowchart LR
  C[Client] --> G[API Gateway :8090]
  G --> D[driver-service :8081]
  G --> E[engineer-service :8082]
  D <-->|OpenFeign| E
  D --> M[(MySQL)]
  E --> N[(MongoDB)]
```

| Dossier | Rôle | Port |
|---|---|---|
| config-server | Configuration centralisée | 8888 |
| eureka-server | Enregistrement et découverte | 8761 |
| driver-server | Gestion des pilotes | 8081 |
| engineer-server | Ingénieurs et stratégies | 8082 |
| api-gateway | Point d'entrée unique | 8090 |

## Technologies

Java 17, Spring Boot 3.3.5, Spring Cloud 2023.0.3, Spring Data JPA, Spring Data MongoDB, OpenFeign, SpringDoc OpenAPI, Docker.

## Lancement

1. Démarrer les bases de données :

```bash
docker run -d --name f1-mysql -e MYSQL_ROOT_PASSWORD=root -p 3306:3306 mysql:8.4
docker run -d --name f1-mongo -p 27017:27017 mongo:7
```

2. Lancer les services dans cet ordre : config-server, eureka-server, driver-server, engineer-server, api-gateway.

Les données (22 pilotes, leurs ingénieurs et les arrêts au GP du Qatar 2026) sont insérées au premier démarrage.

## API (via http://localhost:8090)

| Méthode | URL | Description |
|---|---|---|
| GET | /drivers | Liste des pilotes |
| GET | /drivers/{id} | Un pilote |
| POST | /drivers | Ajouter un pilote |
| DELETE | /drivers/{id} | Supprimer un pilote |
| GET | /drivers/{id}/engineer | Ingénieur d'un pilote (Feign) |
| GET | /engineers | Liste des ingénieurs |
| GET | /engineers/{id}/driver | Pilote d'un ingénieur (Feign) |
| GET | /strategies | Liste des stratégies |
| POST | /strategies | Créer une stratégie (Feign) |

## Exceptions personnalisées

- DriverNotFoundException (404)
- DuplicateCarNumberException (409)
- EngineerNotFoundException (404)
- DriverUnavailableException (400)

## Documentation et supervision

- Swagger pilotes : http://localhost:8081/swagger-ui.html
- Swagger ingénieurs : http://localhost:8082/swagger-ui.html
- Tableau de bord Eureka : http://localhost:8761
