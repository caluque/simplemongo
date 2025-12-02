package com.example.simplemongo.services.impl;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import com.example.simplemongo.dto.ArticuloRequestDto;
import com.example.simplemongo.dto.ArticuloResponseDto;
import com.example.simplemongo.entities.Articulo;
import com.example.simplemongo.mappers.ArticuloMapper;
import com.example.simplemongo.repositories.ArticuloRepository;
import com.example.simplemongo.services.ArticuloService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ArticuloServiceImpl implements ArticuloService {

    private final ArticuloRepository articuloRepository;
    private final ArticuloMapper articuloMapper;

    @Override
    public List<ArticuloResponseDto> obtenerArticulos() {
        List<Articulo> list = articuloRepository.findAll();

        return articuloMapper.toDtoList(list);
    }

    @Override
    public ArticuloResponseDto obtenerArticuloPorId(String id) {
        Articulo articulo = articuloRepository.findById(id)
            .orElseThrow();

        return articuloMapper.toDto(articulo);
    }

    @Override
    public ArticuloResponseDto agregarArticulo(ArticuloRequestDto dto) {
        Articulo articulo = articuloMapper.toEntity(dto);
        Articulo articuloNuevo = articuloRepository.save(articulo);

        return articuloMapper.toDto(articuloNuevo);
    }

    @Override
    public ArticuloResponseDto actualizarArticulo(String id, ArticuloRequestDto dto) {
        if(!articuloRepository.existsById(id)) {
            throw new RuntimeException();
        }

        Articulo articulo = articuloMapper.toEntity(dto);
        articulo.setId(id);

        
        Articulo articuloActualizado = articuloRepository.save(articulo);

        return articuloMapper.toDto(articuloActualizado);
    }

    @Override
    public void eliminarArticuloPorId(String id) {
        if(!articuloRepository.existsById(id)) {
            throw new RuntimeException();
        }

        articuloRepository.deleteById(id);
    }
}
