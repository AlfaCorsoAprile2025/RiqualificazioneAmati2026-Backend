# 📚 Library Management System – Backend

Questa parte del progetto gestisce la logica e i dati dell’applicazione.

Si occupa di organizzare, salvare e aggiornare le informazioni relative ai libri presenti nella biblioteca.

## Descrizione


Riceve le richieste dall’interfaccia e le elabora, garantendo che i dati siano corretti, aggiornati e sempre disponibili.


### Cosa fa

Il backend permette di:

- Gestire l’inventario dei libri
- Salvare nuovi libri
- Aggiornare le informazioni esistenti
- Rimuovere libri
- Fornire i dati richiesti dal frontend

---

## Ruolo nel progetto

Il backend si occupa di:

- Gestire i dati della biblioteca
- Controllare le operazioni sui libri
- Fornire le informazioni necessarie al frontend

##  Stack Tecnologico

* Java 17
* Spring Boot 3.5
* Architettura REST (porta 8080)

---

##  Avvio del progetto

Il backend viene avviato tramite Docker Compose o dockerfile:

```bash
docker-compose up

docker build + docker run
```
## API REST

Il backend espone un insieme di API REST per la gestione dei libri.

Le operazioni principali includono:

Creazione di un libro
Lettura dei libri (singoli o lista)
Aggiornamento delle informazioni di un libro
Eliminazione di un libro

Tutte le API utilizzano il formato JSON e seguono le convenzioni REST.

## Documentazione API (OpenAPI)

Le API sono documentate tramite OpenAPI (Swagger).

Dopo l’avvio del progetto è possibile accedere alla documentazione interattiva:

## Gerarchia

## Struttura del Progetto

- **src/**
  - **main/**
    - **java/**
      - **com/**
        - **biblioteca/** (Package principale dell'applicazione)
          - **config/**: Classi di configurazione del framework 
          - **controller/**: Gestione degli endpoint API e delle richieste HTTP 
          - **model/**: Definizione delle entità e degli oggetti di dati
            - **error/**: Classi per la gestione personalizzata delle eccezioni
            - **libro/**: Classi DTO, Entity e Filter relative alla risorsa Libro
          - **repository/**: Interfacce per l'accesso al database 
          - **service/**: Logica di business dell'applicazione 
        - **example.backend/**
          - `DemoApplication.java`: Classe main che avvia l'applicazione Spring Boot
    - **resources/**
      - **static/**: File statici 
      - **templates/**: Template engine 
      - `application.properties`: File di configurazione dell'applicazione
  - **test/**
    - **java/**
      - **com.example.backend/**: Classi di test unitari e di integrazione 