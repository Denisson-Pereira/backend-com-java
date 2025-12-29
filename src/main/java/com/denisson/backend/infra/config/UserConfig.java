package com.denisson.backend.infra.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.denisson.backend.application.useCases.user.LoginUseCase;
import com.denisson.backend.application.useCases.user.RegisterUserUseCase;
import com.denisson.backend.domain.repositories.IUserRepository;
import com.denisson.backend.domain.security.IAuthenticator;
import com.denisson.backend.domain.security.IPasswordHasher;

@Configuration
public class UserConfig {
    
    private final IUserRepository repository;
    private final IPasswordHasher hasher;
    private final IAuthenticator authenticator;

    public UserConfig(IUserRepository repository, IPasswordHasher hasher, IAuthenticator authenticator) {
        this.repository = repository;
        this.hasher = hasher;
        this.authenticator = authenticator;
    }

    @Bean
    LoginUseCase loginUseCase() {
        return new LoginUseCase(authenticator);
    }

    @Bean
    RegisterUserUseCase registerUserUseCase() {
        return new RegisterUserUseCase(repository, hasher);
    }


}
