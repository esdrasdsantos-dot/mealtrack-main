package com.mealtrack.teste;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.mealtrack.controller.RestauranteController;
import com.mealtrack.model.Restaurante;
import com.mealtrack.repository.RestauranteRepository;
import com.mealtrack.exception.RestauranteNaoEncontradoException;

@ExtendWith(MockitoExtension.class)
public class restauranteTeste {

    @Mock
    private RestauranteRepository repository;

    @InjectMocks
    private RestauranteController controller;

    @Test
    void deveListarRestaurantePorId() {
        // Arrange
        Restaurante restauranteFake = new Restaurante(
                15,
                "Restaurante Teste Sabor",
                "10211656515",
                "restaurante@gmail.com",
                "71981256598",
                "Descida do Cabula",
                LocalDate.of(2020, 1, 10));

        when(repository.findById(15)).thenReturn(Optional.of(restauranteFake));

        // Act
        Restaurante resultado = controller.buscarPorId(15);

        // Assert
        assertNotNull(resultado);
        assertEquals("Restaurante Teste Sabor", resultado.getNome());
        verify(repository, times(1)).findById(15);
        System.out.println("TESTE PASSOU!");

    }

    @Test
    void deveRetornarErroQuandoIdNaoExiste() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        RestauranteNaoEncontradoException exception = assertThrows(
                RestauranteNaoEncontradoException.class,
                () -> controller.buscarPorId(99));

        assertEquals("Restaurante não encontrado", exception.getMessage());

        verify(repository, times(1)).findById(99);

        System.out.println("TESTE PASSOU! Exceção capturada: " + exception.getMessage());
    }

}
