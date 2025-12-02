package com.example.simplemongo.exceptions;

public class ArticuloExisteException extends RuntimeException{

    public ArticuloExisteException(String nombre) {
        super("El articulo " + nombre + " ya existe");
    }

}
