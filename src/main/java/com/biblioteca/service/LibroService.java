package com.biblioteca.service;

import com.biblioteca.model.libro.Libro;
import com.biblioteca.model.libro.LibroFilter;
import com.biblioteca.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    private final LibroRepository repository;

    public LibroService(LibroRepository repository) {
        this.repository = repository;
    }

    public List<Libro> getTutti()       { return repository.findAll(); }

    public List<Libro> getLibri(LibroFilter filter, int page, int size) {
        return repository.findFiltered(filter, page, size);
    }

    public List<Libro> getDisponibili() { return repository.findDisponibili(); }

    public Optional<Libro> getById(String id) { return repository.findById(id); }

    public Libro create(Libro libro)    { return repository.create(libro); }

    public Optional<Libro> update(String id, Libro libro) {
        return repository.findById(id).map(esistente -> {
            libro.setId(id);
            return repository.update(libro);
        });
    }

    public boolean deleteById(String id) { return repository.delete(id); }
}