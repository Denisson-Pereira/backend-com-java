package com.denisson.backend.application.dtos;

import java.math.BigDecimal;

public record CreateProductDTO(
        String name,
        BigDecimal price
) {}
