package com.denisson.backend.application.useCases.user;

import com.denisson.backend.application.dtos.RegisterUserDTO;
import com.denisson.backend.domain.entities.User;
import com.denisson.backend.domain.repositories.IUserRepository;
import com.denisson.backend.domain.security.IPasswordHasher;

public class RegisterUserUseCase {
    private final IUserRepository repository;
    private final IPasswordHasher hasher;

    public RegisterUserUseCase(IUserRepository repository, IPasswordHasher hasher) {
        this.repository = repository;
        this.hasher = hasher;
    }

    public User execute(RegisterUserDTO dto) {
        if (repository.existsLogin(dto.login())) {
            throw new IllegalArgumentException("Usuário já cadastrado");
        }

        String hash = hasher.hash(dto.password());

        User user = new User(
            dto.name(),
            dto.login(),
            hash,
            dto.role()
        );

        return repository.save(user);
    }
}
