package com.example.simplemongo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ArticuloRequestDto {

    @NotNull(message = "El campo nombre no debe ser nulo")
    @NotBlank(message = "El campo nombre no debe estar vacio")
    @Size(max = 50, message = "El campo nombre no debe tener mas de 50 caracteres")
    private String nombre;

    private int precio;

}
