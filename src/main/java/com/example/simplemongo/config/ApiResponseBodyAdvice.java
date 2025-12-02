package com.example.simplemongo.config;

import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import com.example.simplemongo.controllers.ArticuloController;
import com.example.simplemongo.dto.ApiMeta;
import com.example.simplemongo.dto.ApiResponse;

@ControllerAdvice
public class ApiResponseBodyAdvice implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(MethodParameter returnType, Class converterType) {
        boolean isArticuloController = returnType.getContainingClass()
            .equals(ArticuloController.class);

        return isArticuloController;
    }

    @Override
    public Object beforeBodyWrite(Object body,
            MethodParameter returnType,
            MediaType selectedContentType,
            Class selectedConverterType,
            ServerHttpRequest request,
            ServerHttpResponse response) {

        ApiMeta meta = new ApiMeta();

        return new ApiResponse(meta, body, null);
    }

}
