package com.biblioteca.repository;


import com.biblioteca.model.libro.Libro;
import com.biblioteca.model.libro.LibroEntity;
import com.biblioteca.model.libro.LibroFilter;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class LibroRepository {
    private final List<Libro> catalogo = new ArrayList<>(List.of(
            new LibroEntity(1L, "Il Nome della Rosa", new ArrayList<>(List.of("Umberto Eco")), "978-88-452-0064-0", true),
            new LibroEntity(2L, "Se questo è un uomo", new ArrayList<>(List.of("Primo Levi")), "978-88-06-18921-1", true),
            new LibroEntity(3L, "I Promessi Sposi", new ArrayList<>(List.of("Alessandro Manzoni")), "978-88-17-17234-3", false),
            new LibroEntity(4L, "Fondazione", new ArrayList<>(List.of("Isaac Asimov")), "978-88-04-33653-2", true),
            new LibroEntity(5L, "Il Signore degli Anelli", new ArrayList<>(List.of("J.R.R. Tolkien")), "978-88-452-2616-9", false),
            new LibroEntity(6L, "Harry Potter e la Pietra Filosofale", new ArrayList<>(List.of("J.K. Rowling")), "978-88-17-99999-0", true),
            new LibroEntity(7L, "1984", new ArrayList<>(List.of("George Orwell")), "978-88-17-88888-1", true),
            new LibroEntity(8L, "Il Gattopardo", new ArrayList<>(List.of("Giuseppe Tomasi di Lampedusa")), "978-88-17-77777-2", false),
            new LibroEntity(9L, "La coscienza di Zeno", new ArrayList<>(List.of("Italo Svevo")), "978-88-17-66666-3", true),
            new LibroEntity(10L, "Il piccolo principe", new ArrayList<>(List.of("Antoine de Saint-Exupéry")), "978-88-17-55555-4", true),
            new LibroEntity(11L, "Dracula", new ArrayList<>(List.of("Bram Stoker")), "978-88-17-44444-5", false)
    ));

    public List<Libro> findAll() {
        return catalogo;
    }

    public List<Libro> findFiltered(LibroFilter filter, int page, int size) {
        return catalogo.stream()
                .filter(l -> filter.getId() == null || l.getId().equals(filter.getId()))
                .filter(l -> filter.getTitolo() == null || l.getTitolo().toLowerCase()
                        .contains(filter.getTitolo().toLowerCase()))
                .filter(l -> {
                    if (filter.getAutori() == null || filter.getAutori().isEmpty()) return true;

                    String autoreFiltro = filter.getAutori().get(0).trim().toLowerCase();

                    return l.getAutori() != null &&
                            l.getAutori().stream()
                                    .map(String::toLowerCase)
                                    .anyMatch(a -> a.contains(autoreFiltro));
                })
                .filter(l -> filter.getIsbn() == null || l.getIsbn().equals(filter.getIsbn()))
                .filter(l -> filter.getDisponibile() == null || l.getDisponibile().equals(filter.getDisponibile()))
                .skip((long) page * size)
                .limit(size)
                .toList();
    }

    public Optional<Libro> findById(Long id) {
        return catalogo.stream().filter(l -> l.getId().equals(id)).findFirst();
    }

    public List<Libro> findDisponibili() {
        return catalogo.stream().filter(Libro::getDisponibile).toList();
    }

    public Boolean create(Libro libro) {
        if (libro == null)
            return false;
        try {
            catalogo.add(libro);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public Boolean update(Libro libro) {
        if (libro == null)
            return false;
        for (Libro l : catalogo) {
            if (l.getId().equals(libro.getId())) {
                l.setTitolo(libro.getTitolo());
                l.setAutori(libro.getAutori());
                l.setIsbn(libro.getIsbn());
                l.setDisponibile(libro.getDisponibile());
                return true;
            }
        }
        return false;
    }

    public Boolean delete(Long id) {

        return catalogo.removeIf(l -> l.getId().equals(id));
    }
}
