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
        return ResponseEntity.badRequest()
                .body(new ApiError(Tipo.VALIDAZIONE, dettagli));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleInatteso(Exception ex) {
        log.error("Errore interno non atteso", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiError(Tipo.INTERNO, "Errore interno del server."));
    }

    @GetMapping
    public ResponseEntity<List<Libro>> getLibri(
            @RequestParam(required = false) String id,
            @RequestParam(required = false) String titolo,
            @RequestParam(required = false) String autore,
            @RequestParam(required = false) String isbn,
            @RequestParam(required = false) Boolean disponibile,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        log.info("GET /api/libri - id={} titolo={} autore={} isbn={} disponibile={} page={} size={}",
                id, titolo, autore, isbn, disponibile, page, size);

        LibroFilter filtro = new LibroFilter();
        filtro.setId(id);
        filtro.setTitolo(titolo);
        filtro.setAutori(autore != null ? new ArrayList<>(List.of(autore)) : null);
        filtro.setIsbn(isbn);
        filtro.setDisponibile(disponibile);

        return ResponseEntity.ok(service.getLibri(filtro, page, size));
    }

    @GetMapping("/count")
    public ResponseEntity<Integer> count() {
        log.info("GET /api/libri/count");
        return ResponseEntity.ok(service.getTutti().size());
    }

    @GetMapping("/disponibili")
    public ResponseEntity<List<Libro>> disponibili() {
        log.info("GET /api/libri/disponibili");
        return ResponseEntity.ok(service.getDisponibili());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> perId(@PathVariable String id) {
        log.info("GET /api/libri/{}", id);
        return service.getById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> {
                    log.warn("Libro con id={} non trovato", id);
                    return ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body(new ApiError(Tipo.NON_TROVATO, "Nessun libro trovato con id " + id));
                });
    }

    @PostMapping
    public ResponseEntity<?> crea(@Valid @RequestBody LibroEntity libro) {
        log.info("POST /api/libri - creazione: {}", libro.getTitolo());
        Libro creato = service.create(libro);
        log.debug("Libro creato con id={}", creato.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(creato);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> aggiorna(@PathVariable String id,
                                      @Valid @RequestBody LibroEntity libro) {
        log.info("PUT /api/libri/{}", id);
        return service.update(id, libro)
                .<ResponseEntity<?>>map(aggiornato -> {
                    log.debug("Libro id={} aggiornato", id);
                    return ResponseEntity.ok(aggiornato);
                })
                .orElseGet(() -> {
                    log.warn("Update fallito: libro id={} non trovato", id);
                    return ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body(new ApiError(Tipo.NON_TROVATO, "Nessun libro trovato con id " + id));
                });
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> elimina(@PathVariable String id) {
        log.info("DELETE /api/libri/{}", id);
        if (service.deleteById(id)) {
            log.debug("Libro id={} eliminato", id);
            return ResponseEntity.noContent().build();
        }
        log.warn("Delete fallito: libro id={} non trovato", id);
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiError(Tipo.NON_TROVATO, "Nessun libro trovato con id " + id));
    }
}