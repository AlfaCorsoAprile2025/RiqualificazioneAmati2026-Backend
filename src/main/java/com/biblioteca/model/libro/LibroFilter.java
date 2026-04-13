package com.biblioteca.model.libro;

import lombok.Data;
import java.util.List;

@Data
public class LibroFilter {
    private String id;
    private String titolo;
    private List<String> autori;
    private String isbn;
    private Boolean disponibile;
}