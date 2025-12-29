package com.denisson.backend.application.dtos;

import com.denisson.backend.domain.enums.Role;

public record RegisterUserDTO(
    String name,
    String login,
    String password,
    Role role
) {}
