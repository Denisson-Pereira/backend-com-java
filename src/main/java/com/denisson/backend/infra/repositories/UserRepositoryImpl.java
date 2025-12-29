package com.denisson.backend.infra.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.denisson.backend.domain.entities.User;
import com.denisson.backend.domain.enums.Role;
import com.denisson.backend.domain.repositories.IUserRepository;

@Repository
public class UserRepositoryImpl implements IUserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<User> USER_ROW_MAPPER = (rs, rowNum) -> new User(
        rs.getString("name"),
        rs.getString("login"),
        rs.getString("password"),
        Role.fromValue(rs.getString("role"))
    );


    @Override
    public User save(User user) {
        String sql = "INSERT INTO users (name, login, password, role) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, user.getName(), user.getLogin(), user.getPassword(), user.getRole().getValue());

        return user;
    }

    @Override
    public List<User> findAll() {
        String sql = "SELECT * FROM users";
        return jdbcTemplate.query(sql, USER_ROW_MAPPER);
    }

    @Override
    public boolean existsLogin(String login) {
        String sql = "SELECT COUNT(*) FROM users WHERE login = ?";

        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, login);

        return count != null && count > 0;
    }

    @Override
    public Optional<User> findByLogin(String login) {
        String sql = "SELECT * FROM users WHERE login = ?";
        try {
            User user = jdbcTemplate.queryForObject(sql, USER_ROW_MAPPER, login);

            return Optional.of(user);
        } catch (Exception e) {
            return Optional.empty();
        }
    }
    
}
