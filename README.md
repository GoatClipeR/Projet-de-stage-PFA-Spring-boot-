# 🏦 Génération de RIB Bancaire — Spring Boot

API backend de génération et gestion de RIB (Relevé d'Identité Bancaire), développée en **Spring Boot**.

Projet réalisé dans le cadre d'un stage *Application Intern* chez **Attijari Wafabank** (Casablanca, juillet-août 2025), au sein du département IT Development & DevOps, avec un frontend React associé (non inclus dans ce repo).

## 📌 Fonctionnalités

- **Génération de RIB** : création à partir du code devise, du code agence et de la série de compte (`POST /ribs`)
- **Consultation, mise à jour et suppression** des RIB (`GET /ribs`, `PUT /ribs/{id}`, `DELETE /ribs/{id}`)
- **Gestion des agences** (`AgenceController`) et **gestion des clients** (`ClientController`)
- **Import en masse via CSV** : upload d'un fichier CSV (`POST /batch/upload-csv`) puis traitement par un job **Spring Batch** (`POST /batch/import-ribs`)

## 🛠️ Stack technique

- **Backend** : Java, Spring Boot, Spring Data JPA, Spring Batch
- **Base de données** : H2 (fichier local `./data/ribdb`), console H2 activée sur `/h2-console`
- **Build** : Maven
- **Frontend** : React (non inclus dans ce repo) — le CORS est configuré pour `http://localhost:3000`

## 🚀 Lancer le projet en local

```bash
./mvnw spring-boot:run
```

L'API démarre sur `http://localhost:8080`.

## 📂 Structure du projet

```
src/main/java/com/example/ribgen/
├── controller/   # AgenceController, BatchController, ClientController, RibController
├── service/
├── repository/
├── model/
├── dto/
└── config/
```

## 👤 Auteur

Mohamed Bouhassoune
