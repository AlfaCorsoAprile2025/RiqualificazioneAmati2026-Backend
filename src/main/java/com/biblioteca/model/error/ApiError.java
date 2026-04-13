package com.biblioteca.model.error;

import java.time.Instant;

public class ApiError {

    public enum Tipo { VALIDAZIONE, NON_TROVATO, INTERNO }

    private final Tipo tipo;
    private final String messaggio;
    private final Instant timestamp = Instant.now();

    public ApiError(Tipo tipo, String messaggio) {
        this.tipo      = tipo;
        this.messaggio = messaggio;
    }

    public Tipo getTipo()        { return tipo; }
    public String getMessaggio() { return messaggio; }
    public Instant getTimestamp(){ return timestamp; }
}
