# Contributing to Biblioteca Backend 

Segui queste linee guida.

---

## Workflow di Sviluppo

Utilizziamo un approccio basato su **Feature Branching**. Non fare mai commit direttamente sul ramo `main`.

1. **Fork** del repository e creazione di un branch locale:
   `git checkout -b feature/nome-della-tua-feature` o `fix/descrizione-bug`.
2. **Sviluppo**: Scrivi il codice seguendo gli standard definiti sotto.
3. **Test**: Assicurati che tutti i test esistenti passino e aggiungine di nuovi per le tue modifiche.
4. **Push**: Carica il tuo branch e apri una **Pull Request (PR)** verso il branch `main`.

---

##  Standard di Codifica (Clean Code)

Il progetto segue l'architettura **Layered (Controller-Service-Repository)**. Mantieni le responsabilità separate:

* **Controller**: Solo gestione delle rotte e validazione degli input (DTO). Nessuna logica di business.
* **Service**: Qui risiede la logica applicativa. Se una funzione diventa troppo complessa, spezzala in sotto-metodi.
* **Repository**: Interazione con il database tramite Spring Data JPA.

### Naming Convention
- Classi e Interfacce: `PascalCase` (es. `LibroService`).
- Variabili e Metodi: `camelCase` (es. `findAllLibri()`).
- Costanti: `SCREAMING_SNAKE_CASE` (es. `MAX_PAGE_SIZE`).

---


## 📦 Gestione dei Commit

I messaggi dei commit devono essere chiari e seguire il formato [Conventional Commits](https://www.conventionalcommits.org/):

- `feat:` una nuova funzionalità.
- `fix:` correzione di un bug.
- `docs:` modifiche alla documentazione.
- `refactor:` modifiche al codice che non correggono bug né aggiungono funzioni.

---

## 🛡 Sicurezza

- Non caricare mai file `application.properties` contenenti password reali o chiavi API.
- Usa le variabili d'ambiente per i dati sensibili.
- Prima di sottomettere, verifica che non ci siano vulnerabilità note nelle dipendenze aggiornando il `pom.xml`.

---

**Grazie per il tuo contributo!**
