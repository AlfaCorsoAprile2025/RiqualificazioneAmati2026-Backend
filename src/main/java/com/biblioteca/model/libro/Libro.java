package com.biblioteca.model.libro;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.ArrayList;


@Data
@Document(collection = "books")
@AllArgsConstructor
@NoArgsConstructor
public abstract class Libro {
    @Id
    private String id;
    private String titolo;
    private ArrayList<String> autori;
    private String isbn;
    private Boolean disponibile;
}
