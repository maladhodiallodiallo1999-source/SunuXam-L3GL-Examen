# SunuXam - Application de Gestion de Concours

Application web permettant de digitaliser et gerer l'integralite d'un concours de recrutement : inscription des candidats, depot de dossiers, saisie des notes, publication des resultats.

Projet realise dans le cadre de l'examen de Licence 3 Genie Logiciel.

## Stack technique

Backend :
- Java 17+ / Spring Boot 4.1.1
- Spring Security + JWT
- Spring Data JPA / Hibernate
- PostgreSQL
- Swagger / OpenAPI

Frontend :
- Angular 22
- Bootstrap 5
- TypeScript

## Prerequis

- Java 17 ou superieur
- Node.js 18+ et Angular CLI
- PostgreSQL 15+
- Maven (ou utiliser le wrapper mvnw fourni)

## Installation et lancement du Backend

1. Se placer dans le dossier backend : cd sunuxam-backend/sunuxam-backend

2. Creer la base de donnees PostgreSQL : CREATE DATABASE sunuxam_db;

3. Configurer la connexion dans src/main/resources/application.properties avec vos identifiants PostgreSQL.

4. Lancer l'application : mvn spring-boot:run

Le backend demarre sur http://localhost:8080
Documentation API (Swagger) : http://localhost:8080/swagger-ui/index.html

## Installation et lancement du Frontend

1. Se placer dans le dossier frontend : cd sunuxam-frontend

2. Installer les dependances : npm install

3. Lancer le serveur de developpement : ng serve

Le frontend demarre sur http://localhost:4200

## Comptes de test

Candidat : creer un compte via la page /register
Admin : bah@gmail.com (mot de passe defini lors de l'inscription)

## Fonctionnalites principales

Espace Candidat :
- Inscription et connexion securisee (JWT)
- Consultation des concours disponibles
- Depot de candidature avec upload de pieces justificatives (CV, photo, diplome)
- Suivi du statut de candidature
- Consultation des resultats

Espace Administrateur :
- Gestion des utilisateurs (CRUD)
- Gestion des concours (CRUD)
- Gestion des epreuves par concours (CRUD)
- Gestion des candidatures et changement de statut
- Saisie des notes par epreuve
- Publication des resultats

## Structure du projet

SunuXam contient deux dossiers principaux : sunuxam-backend/sunuxam-backend (backend Spring Boot organise en model, repository, service, controller, dto, security, exception, config) et sunuxam-frontend (frontend Angular organise en core, shared, features).

## Auteur

Thierno Maladho Diallo - L3 Genie Logiciel
