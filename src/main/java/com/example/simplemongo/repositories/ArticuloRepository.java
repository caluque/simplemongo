package com.example.simplemongo.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.simplemongo.entities.Articulo;

public interface ArticuloRepository extends MongoRepository<Articulo, String> {
}
