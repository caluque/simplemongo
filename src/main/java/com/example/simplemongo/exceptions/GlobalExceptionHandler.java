package com.example.simplemongo.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;

import com.example.simplemongo.dto.ApiError;
import com.example.simplemongo.dto.ApiMeta;
import com.example.simplemongo.dto.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ArticuloNoExisteException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse handleArticuloNoExisteException(ArticuloNoExisteException ex) {
        ApiMeta meta = new ApiMeta();
        ApiError error = new ApiError(ex.getMessage());

        return new ApiResponse(meta, null, error);
    }

    @ExceptionHandler(ArticuloExisteException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse handleArticuloExisteException(ArticuloExisteException ex) {
        ApiMeta meta = new ApiMeta();
        ApiError error = new ApiError(ex.getMessage());

        return new ApiResponse(meta, null, error);
    }

    // Controla los valores incorrectos en path params y query params
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException ex) {
        ApiMeta meta = new ApiMeta();
        ApiError error = new ApiError(ex.getMessage());

        return new ApiResponse(meta, null, error);
    }

    // Controla los json malformados en las peticiones de entrada
    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
        ApiMeta meta = new ApiMeta();
        ApiError error = new ApiError(ex.getMessage());

        return new ApiResponse(meta, null, error);
    }

    // Controla las validaciones en las propiedades del dto
    // Como @NotNull, @NotBlank, @Size, @Min, @Max, etc
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        String detail = ex.getFieldErrors().stream()
            .map(s -> s.getDefaultMessage())
            .findFirst()
            .orElse("");

        ApiMeta meta = new ApiMeta();
        ApiError error = new ApiError(detail);

        return new ApiResponse(meta, null, error);
    }

    @ExceptionHandler(ResponseStatusException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR) // Si ReponseStatus tiene otro codigo http, agrega el nuevo
    public ApiResponse handleResponseStatusException(ResponseStatusException ex) {
        ApiMeta meta = new ApiMeta();
        ApiError error = new ApiError(ex.getReason());

        return new ApiResponse(meta, null, error);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiResponse handleException(Exception ex) {
        ApiMeta meta = new ApiMeta();
        ApiError error = new ApiError(ex.getMessage());

        return new ApiResponse(meta, null, error);
    }

}
