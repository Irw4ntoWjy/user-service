package com.example.authority_service.user.model;

import java.time.LocalDateTime;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserDto {
    private UUID id;
    private String name;
    private String email;
    private String phone;
    private String password;
    private LocalDateTime createdAt;
    private LocalDateTime lastUpdateAt;

    public static UserDto fromRecord(User user) {
        return new UserDto()
                .setId(user.id())
                .setName(user.name())
                .setEmail(user.email())
                .setPhone(user.phone())
                .setPassword(user.password())
                .setCreatedAt(user.createdAt())
                .setLastUpdateAt(user.lastUpdatedAt());
    }
}
