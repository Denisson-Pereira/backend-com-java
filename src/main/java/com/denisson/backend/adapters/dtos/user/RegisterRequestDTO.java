package com.denisson.backend.adapters.dtos.user;

import com.denisson.backend.domain.enums.Role;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegisterRequestDTO(
    @NotBlank(message = "name é obrigatório")
    String name,

    @NotBlank(message = "login é obrigatório")
    String login,

    @NotBlank(message = "password é obrigatório")
    String password,

    @NotNull(message = "role é obrigatório")
    Role role
) {}
