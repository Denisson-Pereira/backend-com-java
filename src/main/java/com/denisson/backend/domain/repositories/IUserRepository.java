package com.denisson.backend.domain.repositories;

import java.util.List;
import java.util.Optional;

import com.denisson.backend.domain.entities.User;

public interface IUserRepository {
    User save(User user);

    List<User> findAll();

    boolean existsLogin(String login);

    Optional<User> findByLogin(String login);
}
