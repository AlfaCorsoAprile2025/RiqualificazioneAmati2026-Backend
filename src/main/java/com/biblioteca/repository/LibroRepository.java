package com.biblioteca.repository;


import com.biblioteca.model.libro.Libro;
import com.biblioteca.model.libro.LibroEntity;
import com.biblioteca.model.libro.LibroFilter;
import com.mongodb.client.result.DeleteResult;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.awt.print.Book;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class LibroRepository {

    private final MongoTemplate mongoTemplate;

    public LibroRepository(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    public List<Libro> findAll() {
        return mongoTemplate.findAll(Libro.class);
    }

    public Optional<Libro> findById(String id) {
        return Optional.ofNullable(mongoTemplate.findById(id, Libro.class));
    }

    public List<Libro> findDisponibili() {
        Query query = new Query(Criteria.where("disponibile").is(true));
        return mongoTemplate.find(query, Libro.class);
    }

    public List<Libro> findFiltered(LibroFilter filter, int page, int size) {
        Query query = new Query();

        if (filter.getId() != null)
            query.addCriteria(Criteria.where("_id").is(filter.getId()));
        if (filter.getTitolo() != null)
            query.addCriteria(Criteria.where("titolo").regex(filter.getTitolo(), "i"));
        if (filter.getAutori() != null && !filter.getAutori().isEmpty())
            query.addCriteria(Criteria.where("autori").regex(filter.getAutori().get(0).trim(), "i"));
        if (filter.getIsbn() != null)
            query.addCriteria(Criteria.where("isbn").is(filter.getIsbn()));
        if (filter.getDisponibile() != null)
            query.addCriteria(Criteria.where("disponibile").is(filter.getDisponibile()));

        query.with(PageRequest.of(page, size));
        return mongoTemplate.find(query, Libro.class);
    }

    public List<Libro> findById(LibroFilter filter) {
        Query query = new Query();

        if (filter.getId() != null)
            query.addCriteria(Criteria.where("_id").is(filter.getId()));

        return mongoTemplate.find(query, Libro.class);
    }

    public Libro create(Libro libro) {

        return mongoTemplate.insert(libro);
    }

    public Libro update(Libro libro) {
        return mongoTemplate.save(libro);
    }

    public boolean delete(String id) {
        DeleteResult result = mongoTemplate.remove(
                new Query(Criteria.where("_id").is(id)), Libro.class
        );
        return result.getDeletedCount() > 0;
    }
}