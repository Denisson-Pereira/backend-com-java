package com.denisson.backend.domain.security;

import com.denisson.backend.domain.entities.User;

public interface IAuthenticator {
    User authenticate(String login, String password);
}
