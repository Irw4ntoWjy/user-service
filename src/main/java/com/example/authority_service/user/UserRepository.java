package com.example.authority_service.user;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import com.example.authority_service.user.model.User;

@Repository
public class UserRepository {
    private final JdbcClient jdbcClient;

    public UserRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public UUID create(User user) {
        return jdbcClient.sql("""
                INSERT INTO users (name, email, phone, password, created_at, last_updated_at)
                VALUES (:name, :email, :phone, :password, now(), now())
                RETURNING id
                """)
                .param("name", user.name())
                .param("email", user.email())
                .param("phone", user.phone())
                .param("password", user.password())
                .query(UUID.class)
                .single();
    }

    public void update(UUID id, User user) {
        // customize update query to update only non null fields
        StringBuilder sql = new StringBuilder("UPDATE users SET ");
        Map<String, Object> params = new HashMap<>();

        if (user.email() != null) {
            sql.append("email = :email, ");
            params.put("email", user.email());
        }
        if (user.phone() != null) {
            sql.append("phone = :phone, ");
            params.put("phone", user.phone());
        }
        if (user.password() != null) {
            sql.append("password = :password, ");
            params.put("password", user.password());
        }

        if (params.isEmpty()) {
            throw new IllegalArgumentException("No fields to update");
        }
        sql.append("last_updated_at = now() WHERE id = :id");
        params.put("id", id);

        int update = jdbcClient.sql(sql.toString())
                .params(params)
                .update();

        if (update == 0) {
            throw new RuntimeException("User not found");
        }
    }

    public Optional<User> findUserByName(String name) {
        return jdbcClient.sql("SELECT * FROM users WHERE upper(name) = :name")
                .param("name", name.toUpperCase())
                .query(User.class)
                .optional();
    }

}
