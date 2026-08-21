package com.mealtrack.exception;

import com.mealtrack.model.Restaurante;

public class RestauranteNaoEncontradoException extends RuntimeException {

    public RestauranteNaoEncontradoException(String message) {
        super(message);
    }

}
