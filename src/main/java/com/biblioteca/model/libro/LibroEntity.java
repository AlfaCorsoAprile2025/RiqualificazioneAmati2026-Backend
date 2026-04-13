package com.biblioteca.model.libro;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@Data
@NoArgsConstructor
public class LibroEntity extends Libro {


    public LibroEntity(String id, String titolo, ArrayList<String>  autori, String isbn, Boolean disponibile) {
        this.setId(id);
        this.setTitolo(titolo);
        this.setAutori(autori);
        this.setIsbn(isbn);
        this.setDisponibile(disponibile);
    }


    @Override
    @NotBlank(message = "Il titolo è obbligatorio")
    public String getTitolo() { return super.getTitolo(); }

    @Override
    @NotEmpty(message = "L'autore è obbligatorio")
    public ArrayList<String> getAutori() { return super.getAutori(); }

    @Override
    @NotNull(message = "disponibile è obbligatorio")
    public Boolean getDisponibile() {return super.getDisponibile();}

    @Override
    @NotBlank(message = "isbn è obbligatorio")
    public String getIsbn() {return super.getIsbn();}

}