# Gestion des étudiants — Atelier 5 DevOps

# Gestion des étudiants — Atelier 5 DevOps

![CI](https://github.com/MeryemBennisse/gestion-etudiants/actions/workflows/ci.yml/badge.svg)

API REST de gestion d'étudiants, conteneurisée avec Docker et orchestrée

API REST de gestion d'étudiants, conteneurisée avec Docker et orchestrée
avec Docker Compose (Spring Boot + PostgreSQL).

## Technologies
Java 21 · Spring Boot · Spring Data JPA · PostgreSQL 16 · Maven · Docker · Docker Compose

## Architecture
Le client accède à l'API par le port 8086 de la machine hôte. L'application Java
joint PostgreSQL via le nom de service Docker `db` sur le port interne 5432 ;
ce port n'est pas publié sur l'hôte.

## Démarrage
Créer un fichier `.env` à la racine à partir de `.env.example`, puis :

    docker compose up --build -d
    docker compose ps
    docker compose logs -f web

L'API est alors disponible sur http://localhost:8086

## Endpoints

| Méthode | Chemin | Rôle |
|---|---|---|
| GET | `/api/etudiants` | lister les étudiants |
| GET | `/api/etudiants/{id}` | consulter un étudiant |
| POST | `/api/etudiants` | créer un étudiant |
| PUT | `/api/etudiants/{id}` | modifier un étudiant |
| DELETE | `/api/etudiants/{id}` | supprimer un étudiant |
| GET | `/actuator/health` | état de santé de l'application |

## Image Docker
Le `Dockerfile` utilise un build multi-stage : compilation Maven avec Java 21,
puis copie du seul JAR dans une image JRE allégée, exécutée par un utilisateur
non privilégié (UID 10001).

## Persistance
Les données PostgreSQL sont conservées dans le volume nommé `donnees_postgres`
et survivent à `docker compose down`. Seul `docker compose down -v` les supprime.