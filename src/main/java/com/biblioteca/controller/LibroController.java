package com.biblioteca.controller;

import com.biblioteca.model.error.ApiError;
import com.biblioteca.model.error.ApiError.Tipo;
import com.biblioteca.model.libro.Libro;
import com.biblioteca.model.libro.LibroEntity;
import com.biblioteca.model.libro.LibroFilter;
import com.biblioteca.service.LibroService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/libri")
public class LibroController {

    private static final Logger log = LoggerFactory.getLogger(LibroController.class);

    private final LibroService service;

    public LibroController(LibroService service) {
        this.service = service;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidazione(MethodArgumentNotValidException ex) {
        String dettagli = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .collect(Collectors.joining(", "));
        log.error("Errore di validazione: {}", dettagli);
        return ResponseEntity
                .badRequest()
                .body(new ApiError(Tipo.VALIDAZIONE, dettagli));
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleInatteso(Exception ex) {
        log.error("Errore interno non atteso", ex);
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiError(Tipo.INTERNO, "Errore interno del server. Contatta gli amministratori."));
    }



    @GetMapping
    public ResponseEntity<List<Libro>> getLibri(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String titolo,
            @RequestParam(required = false) String autore,
            @RequestParam(required = false) String isbn,
            @RequestParam(required = false) Boolean disponibile,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        log.info("GET /api/libri?id={} titolo={} autore={} isbn={} disponibile={} page={} size={}",
                id, titolo, autore, isbn, disponibile, page, size);

        LibroFilter filtro = new LibroFilter();
        filtro.setId(id);
        filtro.setTitolo(titolo);
        filtro.setAutori(new ArrayList<>(List.of(autore)));
        filtro.setIsbn(isbn);
        filtro.setDisponibile(disponibile);
        log.info("creato filtro {}", filtro.toString());

        return ResponseEntity.ok(service.getLibri(filtro, page, size));
    }

    @GetMapping("/count")
    public ResponseEntity<Integer> count() {
        log.info("GET /api/libri/count");
        return ResponseEntity.ok(service.getTutti().toArray().length);
    }

    @GetMapping("/disponibili")
    public ResponseEntity<List<Libro>> disponibili() {
        log.info("GET /api/libri/disponibili");
        return ResponseEntity.ok(service.getDisponibili());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> perId(@PathVariable Long id) {
        log.info("GET /api/libri/{}", id);
        return service.getById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> {
                    log.warn("Libro con id={} non trovato", id);
                    return ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body(new ApiError(Tipo.NON_TROVATO,
                                    "Nessun libro trovato con id " + id));
                });
    }

    @PostMapping
    public ResponseEntity<?> crea(@Valid @RequestBody LibroEntity libro) {
        log.info("POST /api/libri - creazione: {}", libro.getTitolo());
        boolean esito = service.create(libro);
        if (esito) {
            log.debug("Libro creato con successo");
            return ResponseEntity.status(HttpStatus.CREATED).body("Libro creato");
        }
        log.warn("Creazione fallita per libro: {}", libro);
        return ResponseEntity.badRequest()
                .body(new ApiError(Tipo.VALIDAZIONE, "Creazione fallita: dati non validi o duplicati"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> aggiorna(@PathVariable Long id,
                                      @Valid @RequestBody LibroEntity libro) {
        log.info("PUT /api/libri/{}", id);
        libro.setId(id);
        boolean esito = service.update(libro);
        if (esito) {
            log.debug("Libro id={} aggiornato", id);
            return ResponseEntity.ok("Libro aggiornato");
        }
        log.warn("Update fallito: libro id={} non trovato", id);
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiError(Tipo.NON_TROVATO,
                        "Nessun libro trovato con id " + id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> elimina(@PathVariable Long id) {
        log.info("DELETE /api/libri/{}", id);
        boolean esito = service.deleteById(id);
        if (esito) {
            log.debug("Libro id={} eliminato", id);
            return ResponseEntity.ok("Libro eliminato");
        }
        log.warn("Delete fallito: libro id={} non trovato", id);
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiError(Tipo.NON_TROVATO,
                        "Nessun libro trovato con id " + id));
    }
}