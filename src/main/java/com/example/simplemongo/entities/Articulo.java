package com.example.simplemongo.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.Data;

@Document(collection = "articulos")
@Data
public class Articulo {

    @Id
    private String id;

    @Field("nombre")
    private String nombre;

    @Field("precio")
    private int precio;

}
