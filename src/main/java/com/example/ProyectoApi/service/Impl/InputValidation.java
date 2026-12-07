package com.example.ProyectoApi.service.Impl;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

final class InputValidation {

    private InputValidation() {
    }

    static void requireText(String value, String field, int maxLength) {
        if (value == null || value.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, field + " es obligatorio");
        }
        validateLength(value, field, maxLength);
    }

    static void optionalText(String value, String field, int maxLength) {
        if (value != null) {
            validateLength(value, field, maxLength);
        }
    }

    private static void validateLength(String value, String field, int maxLength) {
        if (value.length() > maxLength) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    field + " no puede superar " + maxLength + " caracteres");
        }
    }
}
