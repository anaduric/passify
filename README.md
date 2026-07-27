# Passify

### Global Travel & Visa Intelligence Platform

Passify ist eine REST API für Reisende, die ihre Trips planen, Visa-Anforderungen prüfen und Länder entdecken wollen. Die Plattform kombiniert Community-Features wie Bewertungen und Wunschlisten mit intelligenten Visa-Berechnungen.

Entwickelt im Rahmen der Ausbildung bei CODERS.BAY Vienna.

## Tech Stack

- Java 21
- Spring Boot 3.4.1
- Spring Security + JWT
- Spring Data JPA
- H2 Database
- MapStruct
- Lombok
- Swagger / OpenAPI
- Maven

## Projekt starten

### Voraussetzungen

- Java 21
- Maven

### Starten

```bash
mvn spring-boot:run
```

Die App startet auf [http://localhost:8080](http://localhost:8080)

Beim Start werden automatisch Seed-Daten geladen — die API ist sofort testbar!

## Test-Accounts

| Email                                         | Passwort | Rolle |
|-----------------------------------------------|----------|-------|
| [admin@passify.com](mailto:admin@passify.com) | admin123 | ADMIN |
| [user@passify.com](mailto:user@passify.com)   | user123  | USER  |

## API Dokumentation

Swagger UI: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

## Authentifizierung

```
POST /api/auth/login
Content-Type: application/json

{
  "email": "admin@passify.com",
  "password": "admin123"
}
```

Den zurückgegebenen Token bei allen geschützten Endpoints im Header mitsenden: **Authorization: Bearer \<token\>**

## Endpoints Übersicht

### Public — kein Login nötig

| Methode | Endpoint                                  | Beschreibung              |
|---------|-------------------------------------------|---------------------------|
| POST    | `/api/auth/login`                         | Login                     |
| POST    | `/api/auth/register`                      | Registrierung             |
| GET     | `/api/countries`                          | Alle Länder               |
| GET     | `/api/countries/{id}`                     | Land by ID                |
| GET     | `/api/countries/search`                   | Länder suchen             |
| GET     | `/api/countries/by-continent`             | Nach Kontinent filtern    |
| GET     | `/api/travel-alerts`                      | Alle Reisewarnungen       |
| GET     | `/api/travel-alerts/active`               | Aktive Warnungen          |
| GET     | `/api/airlines`                           | Alle Airlines             |
| GET     | `/api/tags`                               | Alle Tags                 |
| GET     | `/api/visa-requirements`                  | Alle Visa-Anforderungen   |
| GET     | `/api/visa-requirements/check`            | Visa Check                |
| GET     | `/api/reviews`                            | Alle Bewertungen          |
| GET     | `/api/statistics/countries/most-visited`  | Meistbesuchte Länder      |
| GET     | `/api/statistics/reviews/top-rated`       | Best bewertete Länder     |
| GET     | `/api/statistics/trips/average-budget`    | Durchschnittliches Budget |
| GET     | `/api/statistics/trips/by-status`         | Trips nach Status         |
| GET     | `/api/statistics/passports/power-ranking` | Passport Power Ranking    |
| GET     | `/api/statistics/countries/reachable`     | Visafreie Länder          |

### Authenticated — Login erforderlich

| Methode | Endpoint                        | Beschreibung         |
|---------|---------------------------------|----------------------|
| GET     | `/api/trips`                    | Eigene Trips         |
| POST    | `/api/trips`                    | Trip erstellen       |
| GET     | `/api/trips/{id}`               | Trip by ID           |
| PUT     | `/api/trips/{id}`               | Trip bearbeiten      |
| DELETE  | `/api/trips/{id}`               | Trip löschen         |
| GET     | `/api/trips/filter`             | Trips filtern        |
| POST    | `/api/reviews`                  | Review schreiben     |
| PUT     | `/api/reviews/{id}`             | Review bearbeiten    |
| DELETE  | `/api/reviews/{id}`             | Review löschen       |
| GET     | `/api/visa-applications`        | Eigene Visa-Anträge  |
| POST    | `/api/visa-applications`        | Antrag stellen       |
| GET     | `/api/users/{userId}/passports` | Eigene Pässe         |
| POST    | `/api/users/{userId}/passports` | Pass hinzufügen      |
| GET     | `/api/users/{userId}/profile`   | Eigenes Profil       |
| PUT     | `/api/users/{userId}/profile`   | Profil bearbeiten    |
| GET     | `/api/users/{userId}/wishlist`  | Eigene Wunschliste   |
| POST    | `/api/users/{userId}/wishlist`  | Land zur Wunschliste |

### Admin only

| Methode | Endpoint                      | Beschreibung          |
|---------|-------------------------------|-----------------------|
| POST    | `/api/countries`              | Land erstellen        |
| PUT     | `/api/countries/{id}`         | Land bearbeiten       |
| DELETE  | `/api/countries/{id}`         | Land löschen          |
| POST    | `/api/travel-alerts`          | Warnung erstellen     |
| PUT     | `/api/travel-alerts/{id}`     | Warnung bearbeiten    |
| DELETE  | `/api/travel-alerts/{id}`     | Warnung löschen       |
| POST    | `/api/tags`                   | Tag erstellen         |
| PUT     | `/api/tags/{id}`              | Tag bearbeiten        |
| DELETE  | `/api/tags/{id}`              | Tag löschen           |
| POST    | `/api/airlines`               | Airline erstellen     |
| PUT     | `/api/airlines/{id}`          | Airline bearbeiten    |
| DELETE  | `/api/airlines/{id}`          | Airline löschen       |
| POST    | `/api/visa-requirements`      | Visa-Regel erstellen  |
| PUT     | `/api/visa-requirements/{id}` | Visa-Regel bearbeiten |
| DELETE  | `/api/visa-requirements/{id}` | Visa-Regel löschen    |
| GET     | `/api/users`                  | Alle User             |
| GET     | `/api/activity-logs`          | Alle Activity Logs    |

## Entities

| Entity          | Beschreibung                        |
|-----------------|-------------------------------------|
| User            | Registrierte Benutzer               |
| UserProfile     | Profildaten des Users               |
| Country         | Länder der Welt                     |
| Passport        | Reisepässe der User                 |
| VisaRequirement | Visa-Anforderungen zwischen Ländern |
| Trip            | Geplante Reisen                     |
| TripEntry       | Einzelne Länder-Stopps einer Reise  |
| TravelAlert     | Reisewarnungen für Länder           |
| Review          | Länderbewertungen                   |
| Wishlist        | Wunschliste der User                |
| VisaApplication | Visa-Anträge                        |
| Tag             | Schlagwörter für Länder             |
| Airline         | Fluglinien                          |
| ActivityLog     | Protokoll aller Änderungen          |

## Erweiterungsfeatures

| Feature               | Beschreibung                                                |
|-----------------------|-------------------------------------------------------------|
| Activity Log          | Protokolliert wer wann was geändert hat                     |
| Scheduled Tasks       | Täglich: abgelaufene Alerts & Visa-Anträge deaktivieren     |
| Statistik-Endpoints   | Meistbesuchte Länder, Top-Rated, Passport Power Ranking     |
| Method-Level Security | `@PreAuthorize` auf ActivityLog Endpoints                   |
| Resource Ownership    | User sieht nur eigene Trips, Pässe, Wishlist & Visa-Anträge |

## Beziehungstypen

| Annotation    | Beziehung                                 |
|---------------|-------------------------------------------|
| `@OneToOne`   | User <-> UserProfile                      |
| `@OneToMany`  | User -> Trips, Trip -> TripEntries        |
| `@ManyToOne`  | TripEntry -> Country, Passport -> Country |
| `@ManyToMany` | Country <-> Tag                           |

## ER-Diagramm

[https://miro.com/app/board/uXjVHUWJpiE=/?focusWidget=3458764644104707987](https://miro.com/app/board/uXjVHUWJpiE=/?focusWidget=3458764644104707987)

## Autor

**Ana Duric**
CODERS.BAY Vienna — FIA Abschlussprojekt 2026