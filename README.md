# Gestion de Bibliothèque (Java + MySQL)

## Description
Une application robuste de gestion de bibliothèque utilisant Java pour la logique métier et MySQL pour la persistance des données. Elle implémente le pattern DAO (Data Access Object) pour une architecture propre.

## Fonctionnalités
- **Gestion des Livres** : Ajout, consultation et suivi de disponibilité.
- **Gestion des Adhérents** : Enregistrement des membres.
- **Système d'Emprunt** : Gestion des prêts et retours avec mise à jour automatique du stock.
- **Persistance SQL** : Utilisation de JDBC pour interagir avec une base de données relationnelle.

## Architecture
- `com.library.model` : Classes métiers (POJO).
- `com.library.dao` : Accès aux données (JDBC).
- `sql/` : Scripts de création de la base de données.

## Prérequis
- Java JDK 17+
- Serveur MySQL
- Pilote JDBC MySQL (mysql-connector-java)
