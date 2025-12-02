package com.example.simplemongo.exceptions;

public class ArticuloNoExisteException extends RuntimeException{

    public ArticuloNoExisteException(int id) {
        super("El articulo con id " + id + " no existe");
    }

}
