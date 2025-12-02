package com.example.simplemongo.services;

import java.util.List;

import com.example.simplemongo.dto.ArticuloRequestDto;
import com.example.simplemongo.dto.ArticuloResponseDto;

public interface ArticuloService {

    List<ArticuloResponseDto> obtenerArticulos();

    ArticuloResponseDto obtenerArticuloPorId(String id);

    ArticuloResponseDto agregarArticulo(ArticuloRequestDto dto);

    ArticuloResponseDto actualizarArticulo(String id, ArticuloRequestDto dto);

    void eliminarArticuloPorId(String id);

}
