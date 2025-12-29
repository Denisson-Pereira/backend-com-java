package com.denisson.backend.domain.entities;

import java.util.Objects;

import com.denisson.backend.domain.enums.Role;

public class User {
    private Long id;
    private String name;
    private String login;
    private String password;
    private Role role;

    public User(String name, String login, String password, Role role) {
        this.name = Objects.requireNonNull(name, "name é obrigatório");
        this.login = Objects.requireNonNull(login, "login é obrigatório");
        this.password = Objects.requireNonNull(password, "password é obrigatório");
        this.role = Objects.requireNonNull(role, "role é obrigatório");
    }

    public User(Long id, String name, String login, String password, Role role) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "name é obrigatório");
        this.login = Objects.requireNonNull(login, "login é obrigatório");
        this.password = Objects.requireNonNull(password, "password é obrigatório");
        this.role = Objects.requireNonNull(role, "role é obrigatório");
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public Role getRole() {
        return role;
    }



}
