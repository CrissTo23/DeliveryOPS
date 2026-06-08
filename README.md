# DeliveryOps Lite

DeliveryOps Lite è una piattaforma full stack per la gestione operativa delle consegne.
L'applicazione permette di organizzare consegne, autisti e veicoli, con accessi differenziati in base al ruolo dell'utente.

## Funzionalità principali

- Registrazione e login con autenticazione JWT
- Gestione dei ruoli `ADMIN`, `DISPATCHER` e `DRIVER`
- Creazione, consultazione e aggiornamento delle consegne
- Filtri e paginazione nella lista delle consegne
- Dettaglio della singola consegna con informazioni operative
- Gestione di autisti e veicoli
- Dashboard con statistiche aggregate sulle consegne
- Aggiornamento del profilo utente, inclusa immagine profilo tramite URL
- Integrazione con API esterne per geocoding e meteo

## Tecnologie utilizzate

### Backend

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- JWT
- PostgreSQL
- Maven

### Frontend

- React
- Vite
- Redux Toolkit
- React Router
- Axios
- Bootstrap

## Ruoli utente

| Ruolo | Permessi principali |
|-------|---------------------|
| `ADMIN` | Accesso completo alle funzionalità operative |
| `DISPATCHER` | Gestione di consegne, autisti, veicoli e dashboard |
| `DRIVER` | Visualizzazione delle proprie consegne e aggiornamento dello stato |

## Utenti demo

| Email | Password | Ruolo |
|-------|----------|-------|
| `admin@deliveryops.com` | `password123` | `ADMIN` |
| `dispatcher@deliveryops.com` | `password123` | `DISPATCHER` |
| `driver@deliveryops.com` | `password123` | `DRIVER` |

## Configurazione database

Il backend usa PostgreSQL. Prima di avviare l'applicazione è necessario creare il database:

```sql
CREATE DATABASE deliveryops;
```

Le credenziali predefinite sono configurate in `backend/src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/deliveryops
spring.datasource.username=postgres
spring.datasource.password=postgres
```

Le tabelle vengono create automaticamente da Hibernate tramite:

```properties
spring.jpa.hibernate.ddl-auto=update
```

## Avvio backend

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

Il backend sarà disponibile su:

```text
http://localhost:8080
```

Al primo avvio vengono caricati automaticamente ruoli, utenti demo e dati iniziali.

## Avvio frontend

```bash
cd frontend
npm install
npm run dev
```

Il frontend sarà disponibile su:

```text
http://localhost:5173
```

## Configurazione principale

| Proprietà | Descrizione | Valore predefinito |
|-----------|-------------|--------------------|
| `spring.datasource.url` | URL di connessione a PostgreSQL | `jdbc:postgresql://localhost:5432/deliveryops` |
| `spring.datasource.username` | Username del database | `postgres` |
| `spring.datasource.password` | Password del database | `postgres` |
| `jwt.secret` | Chiave per la firma dei token JWT | configurata nel file properties |
| `jwt.expiration` | Durata del token in millisecondi | `86400000` |
| `app.cors.allowed-origins` | Origine consentita per il frontend | `http://localhost:5173` |

## API principali

| Metodo | Endpoint | Descrizione |
|--------|----------|-------------|
| `POST` | `/api/auth/register` | Registrazione utente |
| `POST` | `/api/auth/login` | Login e generazione token JWT |
| `GET/PUT` | `/api/profile` | Lettura e aggiornamento profilo |
| `GET/POST/PUT/DELETE` | `/api/drivers` | Gestione autisti |
| `GET/POST/PUT/DELETE` | `/api/vehicles` | Gestione veicoli |
| `GET/POST/PUT/DELETE` | `/api/stores` | Dati dei punti vendita |
| `GET/POST/PUT/DELETE` | `/api/customers` | Dati dei clienti |
| `GET/POST/PUT/DELETE` | `/api/deliveries` | Gestione consegne |
| `PATCH` | `/api/deliveries/{id}/assign` | Assegnazione autista e veicolo |
| `PATCH` | `/api/deliveries/{id}/status` | Aggiornamento stato consegna |
| `GET` | `/api/dashboard/summary` | Riepilogo dashboard |
| `GET` | `/api/dashboard/deliveries-by-status` | Conteggio consegne per stato |
| `GET` | `/api/dashboard/deliveries-by-driver` | Conteggio consegne per autista |
| `GET` | `/api/external/geocode` | Conversione indirizzo in coordinate |
| `GET` | `/api/external/weather` | Meteo in base alle coordinate |

## API esterne

Il backend usa due servizi esterni gratuiti:

- **Nominatim OpenStreetMap**, per ottenere latitudine e longitudine da un indirizzo.
- **Open-Meteo**, per recuperare le condizioni meteo della destinazione.

Le API non richiedono chiavi di accesso.

## Postman

La cartella `postman` contiene una collection pronta per testare le API.

Prima di usare gli endpoint protetti:

1. importare `postman/DeliveryOpsLite.postman_collection.json`;
2. eseguire la richiesta `Auth > Login`;
3. usare il token salvato automaticamente nella collection.

## Struttura del progetto

```text
deliveryops-lite/
|-- backend/     API Spring Boot
|-- frontend/    Applicazione React
|-- postman/     Collection Postman
|-- README.md
```
