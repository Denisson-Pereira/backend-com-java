package com.denisson.backend.infra.security;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;

import com.denisson.backend.domain.entities.User;
import com.denisson.backend.domain.repositories.IUserRepository;
import com.denisson.backend.domain.security.IAuthenticator;

@Component
public class AuthenticatorImpl implements IAuthenticator {

    private final AuthenticationManager authenticationManager;
    private final IUserRepository userRepository;

    public AuthenticatorImpl(AuthenticationManager authenticationManager, IUserRepository userRepository) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
    }

    @Override
    public User authenticate(String login, String password) {
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(login, password));

            return userRepository.findByLogin(login)
                    .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        } catch (AuthenticationException e) {
            throw new IllegalArgumentException("Login ou senha inválidos");
        }
    }

}
