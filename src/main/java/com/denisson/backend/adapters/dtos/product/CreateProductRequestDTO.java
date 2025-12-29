package com.denisson.backend.adapters.dtos.product;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record CreateProductRequestDTO(
    @NotBlank(message = "O nome do produto é obrigatório")
    String name,

    @NotNull(message = "O preço do produto não pode ser nulo")
    @PositiveOrZero(message = "O proço do produto não pode ser negativo")
    BigDecimal price
) {}
