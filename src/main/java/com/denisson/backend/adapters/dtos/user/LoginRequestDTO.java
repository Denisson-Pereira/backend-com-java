package com.denisson.backend.adapters.dtos.user;

import jakarta.validation.constraints.NotBlank;

public record LoginRequestDTO(
    @NotBlank(message = "login é obrigatório")
    String login,

    @NotBlank(message = "password é obrigatório")
    String password
) {}
