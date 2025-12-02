package com.example.simplemongo.controllers;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.simplemongo.dto.ArticuloRequestDto;
import com.example.simplemongo.dto.ArticuloResponseDto;
import com.example.simplemongo.services.ArticuloService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping(value = "articulos")
@AllArgsConstructor
public class ArticuloController {

    private final ArticuloService articuloService;

    @GetMapping
    public List<ArticuloResponseDto> obtenerArticulos() {
        return articuloService.obtenerArticulos();
    }

    @GetMapping("/{id}")
    public ArticuloResponseDto obtenerArticuloPorId(@PathVariable ObjectId id) {
        return articuloService.obtenerArticuloPorId(id.toHexString());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ArticuloResponseDto agregarArticulo(@Valid @RequestBody ArticuloRequestDto dto) {
        return articuloService.agregarArticulo(dto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void actualizarArticulo(
            @PathVariable ObjectId id,
            @Valid @RequestBody ArticuloRequestDto dto) {
        articuloService.actualizarArticulo(id.toHexString(), dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarArticuloPorId(@PathVariable ObjectId id) {
        articuloService.eliminarArticuloPorId(id.toHexString());
    }

}
