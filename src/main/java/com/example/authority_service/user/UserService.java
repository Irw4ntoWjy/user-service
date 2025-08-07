package com.example.authority_service.user;

import java.util.UUID;

import com.example.authority_service.user.model.CreateUserRequestDto;
import com.example.authority_service.user.model.UpdateUserRequestDto;

public interface UserService {
    UUID create(CreateUserRequestDto userRequestDto);

    void update(UUID id, UpdateUserRequestDto userRequestDto);

    String validateUserLogin(String name, String password) throws Exception;
}
