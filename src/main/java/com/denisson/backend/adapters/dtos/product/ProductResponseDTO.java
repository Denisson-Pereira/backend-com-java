package com.denisson.backend.adapters.dtos.product;

import java.math.BigDecimal;

public record ProductResponseDTO(
    Long id,
    String name,
    BigDecimal price
) {}
