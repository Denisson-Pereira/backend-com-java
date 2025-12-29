package com.denisson.backend.application.useCases.user;

import com.denisson.backend.application.dtos.LoginDTO;
import com.denisson.backend.domain.entities.User;
import com.denisson.backend.domain.repositories.IUserRepository;
import com.denisson.backend.domain.security.IAuthenticator;
import com.denisson.backend.domain.security.IPasswordHasher;

public class LoginUseCase {
    private final IAuthenticator authenticator;


    public LoginUseCase(IAuthenticator authenticator) {
        this.authenticator = authenticator;
    }
    
    public User execute(LoginDTO dto) {
        return authenticator.authenticate(dto.login(), dto.password());
    }
}
