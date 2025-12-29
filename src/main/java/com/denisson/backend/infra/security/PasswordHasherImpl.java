package com.denisson.backend.infra.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.denisson.backend.domain.security.IPasswordHasher;

@Component
public class PasswordHasherImpl implements IPasswordHasher {

    private final BCryptPasswordEncoder encoder;

    public PasswordHasherImpl(BCryptPasswordEncoder encoder) {
        this.encoder = encoder;
    }

    @Override
    public String hash(String password) {
        return encoder.encode(password);
    }

    @Override
    public boolean matches(String password, String hashedPassword) {
        return encoder.matches(password, hashedPassword);
    }
    
}
