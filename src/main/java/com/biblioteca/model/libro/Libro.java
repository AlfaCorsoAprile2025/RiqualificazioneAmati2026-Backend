package com.biblioteca.model.libro;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;


@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class Libro {
    private Long id;
    private String titolo;
    private ArrayList<String> autori;
    private String isbn;
    private Boolean disponibile;
}
