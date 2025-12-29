package com.denisson.backend.adapters.dtos.user;

import com.denisson.backend.domain.enums.Role;

public record UserResponseDTO(
        Long id,
        String name,
        String login,
        Role role) {
}
