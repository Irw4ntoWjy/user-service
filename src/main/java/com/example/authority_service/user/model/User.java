package com.example.authority_service.user.model;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.data.annotation.Id;

public record User(
        @Id UUID id,
        String name,
        String email,
        String phone,
        String password,
        LocalDateTime createdAt,
        LocalDateTime lastUpdatedAt) {
}
