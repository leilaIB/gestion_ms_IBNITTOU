# 🚀 Projet Spring Boot Microservices

Architecture microservices complète avec Redis Pub/Sub, Eureka Discovery, Config Server et API Gateway.

## 📋 Services

| Service | Port | Description |
|---------|------|-------------|
| **Config Server** | 8888 | Configuration centralisée |
| **Eureka Discovery** | 8761 | Service registry |
| **Gateway** | 9999 | Point d'entrée API |
| **Service Livres** | 8081 | Gestion des livres |
| **Service Emprunts** | 8082 | Gestion des emprunts |
| **Service Utilisateurs** | 8083 | Gestion des utilisateurs |
| **Redis** | 6379 | Message broker |

## 🏗️ Architecture

```
┌─────────────────┐    ┌──────────────────┐    ┌─────────────────┐
│   Frontend      │───▶│   Gateway (9999) │───▶│  Microservices  │
└─────────────────┘    └──────────────────┘    └─────────────────┘
                                │
                                ▼
                       ┌──────────────────┐
                       │ Eureka (8761)    │
                       └──────────────────┘
                                │
                                ▼
                       ┌──────────────────┐
                       │ Config (8888)    │
                       └──────────────────┘
                                │
                                ▼
                       ┌──────────────────┐
                       │   Redis (6379)   │
                       └──────────────────┘
```

## 🚀 Lancement rapide

### Prérequis
- Java 17+
- Maven 3.6+
- Docker & Docker Compose

### 1. Compilation des services
```bash
mvn clean install
```

### 2. Lancement avec Docker Compose
```bash
docker-compose up -d
```

### 3. Vérification des services
```bash
# Config Server
curl http://localhost:8888/service-livres/default

# Eureka Dashboard
http://localhost:8761

# Gateway Health
curl http://localhost:9999/actuator/health
```

## 📡 API Endpoints

### Gateway Routes
- `http://localhost:9999/service-livres/**` → Service Livres
- `http://localhost:9999/service-emprunts/**` → Service Emprunts  
- `http://localhost:9999/service-utilisateurs/**` → Service Utilisateurs

### Service Livres
```bash
# GET tous les livres
curl http://localhost:9999/service-livres/api/livres

# POST créer un livre
curl -X POST http://localhost:9999/service-livres/api/livres \
  -H "Content-Type: application/json" \
  -d '{"titre":"Spring Boot","auteur":"John Doe","annee":2023,"isbn":"123456"}'

# GET livre par ID
curl http://localhost:9999/service-livres/api/livres/1

# PUT mettre à jour un livre
curl -X PUT http://localhost:9999/service-livres/api/livres/1 \
  -H "Content-Type: application/json" \
  -d '{"titre":"Spring Boot Updated","auteur":"John Doe","annee":2023,"isbn":"123456"}'

# DELETE supprimer un livre
curl -X DELETE http://localhost:9999/service-livres/api/livres/1
```

### Service Emprunts
```bash
# GET tous les emprunts
curl http://localhost:9999/service-emprunts/api/emprunts

# POST créer un emprunt
curl -X POST http://localhost:9999/service-emprunts/api/emprunts \
  -H "Content-Type: application/json" \
  -d '{"livreId":1,"userId":1,"dateEmprunt":"2023-12-01","dateRetour":"2023-12-15"}'
```

### Service Utilisateurs
```bash
# GET tous les utilisateurs
curl http://localhost:9999/service-utilisateurs/api/utilisateurs

# POST créer un utilisateur
curl -X POST http://localhost:9999/service-utilisateurs/api/utilisateurs \
  -H "Content-Type: application/json" \
  -d '{"nom":"Alice","email":"alice@test.com","telephone":"0123456789"}'
```

## 🔄 Redis Pub/Sub

Chaque microservice publie des messages automatiquement lors des opérations CRUD:

- **Création**: Message publié lors de la création d'une entité
- **Modification**: Message publié lors de la mise à jour
- **Suppression**: Message publié lors de la suppression

Tous les services reçoivent ces messages via Redis Subscriber.

## 🧪 Tests

### Lancer les tests unitaires
```bash
# Tests pour tous les services
mvn test

# Tests pour un service spécifique
cd service-livres && mvn test
cd service-emprunts && mvn test
cd service-utilisateurs && mvn test
```

### Tests avec Docker
```bash
# Lancer les services en mode test
docker-compose -f docker-compose.test.yml up
```

## 📊 Monitoring

### Health Checks
- Config Server: `http://localhost:8888/actuator/health`
- Eureka: `http://localhost:8761/actuator/health`
- Gateway: `http://localhost:9999/actuator/health`
- Service Livres: `http://localhost:8081/actuator/health`
- Service Emprunts: `http://localhost:8082/actuator/health`
- Service Utilisateurs: `http://localhost:8083/actuator/health`

### Dashboards
- **Eureka Dashboard**: `http://localhost:8761`
- **H2 Console** (pour chaque service):
  - Service Livres: `http://localhost:8081/h2-console`
  - Service Emprunts: `http://localhost:8082/h2-console`
  - Service Utilisateurs: `http://localhost:8083/h2-console`

## 🔧 Configuration

### Variables d'environnement
```bash
# Redis
SPRING_REDIS_HOST=redis
SPRING_REDIS_PORT=6379

# Eureka
EUREKA_CLIENT_SERVICE_URL_DEFAULTZONE=http://eureka-discovery:8761/eureka

# Config Server
SPRING_CONFIG_URI=http://config-server:8888
```

### Profiles
- `docker`: Pour l'environnement Docker
- `dev`: Pour le développement local
- `prod`: Pour la production

## 🛠️ Développement

### Lancer un service individuellement
```bash
# Service Livres
cd service-livres
mvn spring-boot:run

# Service Emprunts
cd service-emprunts
mvn spring-boot:run

# Service Utilisateurs
cd service-utilisateurs
mvn spring-boot:run
```

### Debug mode
```bash
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=n,address=5005"
```

## 📝 Logs

### Voir les logs Docker
```bash
# Tous les services
docker-compose logs -f

# Service spécifique
docker-compose logs -f service-livres
docker-compose logs -f redis
```

## 🚨 Dépannage

### Problèmes courants
1. **Port déjà utilisé**: Vérifier que les ports 8081, 8082, 8083, 8761, 8888, 9999, 6379 sont libres
2. **Maven build échoue**: Nettoyer avec `mvn clean` puis recompiler
3. **Docker build lent**: Augmenter la mémoire Docker à 4GB minimum
4. **Services ne démarrent pas**: Vérifier les logs avec `docker-compose logs`

### Réinitialisation complète
```bash
# Arrêter et supprimer tous les conteneurs
docker-compose down -v

# Nettoyer les images Docker
docker system prune -a

# Recompiler et relancer
mvn clean install
docker-compose up -d
```

## 📚 Technologies

- **Spring Boot 3.2.0** - Framework principal
- **Spring Cloud 2023.0.0** - Microservices
- **Spring Data JPA** - Persistance
- **H2 Database** - Base de données in-memory
- **Redis** - Message broker
- **Eureka** - Service discovery
- **Spring Cloud Gateway** - API Gateway
- **Docker** - Conteneurisation
- **Maven** - Gestion de dépendances
- **JUnit 5** - Tests unitaires

## 🤝 Contribution

1. Fork le projet
2. Créer une branche feature
3. Commit les changements
4. Push vers la branche
5. Créer une Pull Request

## 📄 Licence

MIT License - voir le fichier LICENSE pour les détails.
