# Bank Account Service 🏦

Une application Spring Boot moderne pour la gestion de comptes bancaires via API REST .

## 📋 Table des matières

- [À propos](#à-propos)
- [Technologies](#technologies)
- [Prérequis](#prérequis)
- [Installation](#installation)
- [Configuration](#configuration)
- [Utilisation](#utilisation)
- [API Endpoints](#api-endpoints)
- [Structure du projet](#structure-du-projet)


## 🎯 À propos

Bank Account Service est une application de gestion de comptes bancaires qui permet d'effectuer des opérations CRUD (Create, Read, Update, Delete) sur des comptes bancaires via une API REST.

### Fonctionnalités principales

- ✅ Création de comptes bancaires
- ✅ Consultation de comptes (liste et détails)
- ✅ Mise à jour de comptes
- ✅ Suppression de comptes
- ✅ API REST complète
- ✅ Documentation Swagger/OpenAPI automatique
- ✅ Base de données H2 embarquée

## 🛠 Technologies

- **Java**: 17
- **Spring Boot**: 3.5.6
- **Spring Data JPA**: Persistance des données
- **Spring Data REST**: Exposition automatique des repositories
- **Spring Web**: API REST
- **Spring GraphQL**: API GraphQL
- **H2 Database**: Base de données embarquée
- **Lombok**: Réduction du code boilerplate
- **SpringDoc OpenAPI**: Documentation API (Swagger UI)
- **Maven**: Gestionnaire de dépendances

## 📦 Prérequis

Avant de commencer, assurez-vous d'avoir installé :

- Java JDK 17 ou supérieur
- Maven 3.6+ (ou utilisez le wrapper Maven inclus)
- Un IDE Java (IntelliJ IDEA, Eclipse, VS Code)

## 🚀 Installation

### 1. Cloner le repository

```bash
git clone <repository-url>
cd bank_account_service
```

### 2. Compiler le projet

```bash
mvn clean install
```

### 3. Lancer l'application

```bash
mvn spring-boot:run
```

Ou avec le wrapper Maven :

```bash
./mvnw spring-boot:run
```

L'application démarre par défaut sur le port **8080**.

## ⚙️ Configuration

### Fichier application.properties

Créez ou modifiez le fichier `src/main/resources/application.properties` :

```properties

spring.application.name=bank_account_service
spring.datasource.url=jdbc:h2:mem:account-db
spring.h2.console.enabled=true
server.port=8080
springdoc.swagger-ui.enabled=true
springdoc.api-docs.enabled=true

```




## 💻 Utilisation

### Accès aux interfaces

- **API REST**: `http://localhost:8080/api/bankAccounts`
- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **Console H2**: `http://localhost:8080/h2-console`


## 📡 API Endpoints

![img.png](img.png)



## 📁 Structure du projet

```
bank_account_service/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/example/bank_account_service/
│   │   │       ├── dtos/              # Data Transfer Objects
│   │   │       ├── entities/          # Entités JPA
│   │   │       ├── enums/             # Énumérations
│   │   │       ├── mappers/           # Mappers Entity <-> DTO
│   │   │       ├── repositories/      # Repositories Spring Data
│   │   │       ├── services/          # Services métier
│   │   │       └── web/               # Contrôleurs REST
│   │   │           └── AccountRestController.java
│   │   └── resources/
│   │       ├── application.properties # Configuration
│   │       ├── static/                # Ressources statiques
│   │       └── templates/             # Templates
│   └── test/
│       └── java/                      # Tests unitaires et d'intégration
├── pom.xml                            # Configuration Maven
└── README.md                          # Ce fichier
```



**Note**: Ce projet est à des fins éducatives et de démonstration. Pour une utilisation en production, des améliorations en termes de sécurité, de gestion des erreurs et de tests sont recommandées.