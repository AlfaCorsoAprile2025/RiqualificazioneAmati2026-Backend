package com.example.backend;


import com.biblioteca.model.libro.Libro;
import com.biblioteca.model.libro.LibroEntity;
import com.biblioteca.model.libro.LibroFilter;
import com.biblioteca.repository.LibroRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.mongodb.core.MongoTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

    @ExtendWith(MockitoExtension.class)
    class LibroRepositoryTest {
        /*
        @Mock
        private MongoTemplate mongoTemplate;

        private LibroRepository repository;

        @BeforeEach
        void setUp() {

            repository = new LibroRepository(mongoTemplate);
        }

        @Test
        @DisplayName("Dovrebbe trovare tutti i libri iniziali")
        void testFindAll() {
            List<Libro> risultato = repository.findAll();
            assertThat(risultato).hasSize(11);
        }

        @Test
        @DisplayName("Dovrebbe filtrare i libri per titolo (case insensitive)")
        void testFindFilteredByTitolo() {
            LibroFilter filtro = new LibroFilter();
            filtro.setTitolo("nome"); // "Il Nome della Rosa"

            List<Libro> risultato = repository.findFiltered(filtro, 0, 10);

            assertThat(risultato).hasSize(1);
            assertThat(risultato.get(0).getTitolo()).containsIgnoringCase("Nome");
        }

        @Test
        @DisplayName("Dovrebbe gestire la paginazione correttamente")
        void testPagination() {
            LibroFilter filtro = new LibroFilter(); // Filtro vuoto = tutti i libri

            // Pagina 0, size 5 -> primi 5 libri
            List<Libro> pagina1 = repository.findFiltered(filtro, 0, 5);
            // Pagina 1, size 5 -> successivi 5 libri
            List<Libro> pagina2 = repository.findFiltered(filtro, 1, 5);

            assertThat(pagina1).hasSize(5);
            assertThat(pagina2).hasSize(5);
            assertThat(pagina1.get(0).getId()).isNotEqualTo(pagina2.get(0).getId());
        }*/
/*
        @Test
        @DisplayName("Dovrebbe creare un nuovo libro")
        void testCreate() {
            LibroEntity nuovo = new LibroEntity(12L, "Dune",new ArrayList<>(List.of("Frank Herbert")) , "978-88-04-71922-4", true);

            Boolean creato = repository.create(nuovo);

            assertThat(creato).isTrue();
            assertThat(repository.findAll()).hasSize(12);
            assertThat(repository.findById(12L)).isPresent();
        }

        @Test
        @DisplayName("Dovrebbe aggiornare un libro esistente")
        void testUpdate() {
            // Recuperiamo il primo libro (ID 1)
            LibroEntity update = new LibroEntity(1L, "Titolo Aggiornato",new ArrayList<>(List.of("Eco")), "ISBN-NEW", false);


            Boolean esito = repository.update(update);

            assertThat(esito).isTrue();
            Optional<Libro> cercato = repository.findById(1L);
            assertThat(cercato).isPresent();
            assertThat(cercato.get().getTitolo()).isEqualTo("Titolo Aggiornato");
            assertThat(cercato.get().getDisponibile()).isFalse();
        }
        */

        /*
        @Test
        @DisplayName("Dovrebbe eliminare un libro per ID")
        void testDelete() {
            String idDaEliminare = "";

            Boolean eliminato = repository.delete(idDaEliminare);

            assertThat(eliminato).isTrue();
            assertThat(repository.findById(idDaEliminare)).isEmpty();
        }

        @Test
        @DisplayName("Dovrebbe restituire solo i libri disponibili")
        void testFindDisponibili() {
            List<Libro> disponibili = repository.findDisponibili();

            assertThat(disponibili).allMatch(Libro::getDisponibile);
        }

         */
    }