package com.denisson.backend.domain.security;

public interface IPasswordHasher {

    String hash(String password);

    boolean matches(String password, String hashedPassword);
}
