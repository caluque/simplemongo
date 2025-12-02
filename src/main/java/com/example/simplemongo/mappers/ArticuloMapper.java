package com.example.simplemongo.mappers;

import java.util.List;

import org.mapstruct.Mapper;

import com.example.simplemongo.dto.ArticuloRequestDto;
import com.example.simplemongo.dto.ArticuloResponseDto;
import com.example.simplemongo.entities.Articulo;

@Mapper(componentModel = "spring")
public interface ArticuloMapper {

    Articulo toEntity(ArticuloRequestDto dto);

    ArticuloResponseDto toDto(Articulo articulo);

    List<ArticuloResponseDto> toDtoList(List<Articulo> list);

}
