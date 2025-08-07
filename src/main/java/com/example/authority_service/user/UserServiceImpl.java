package com.example.authority_service.user;

import com.example.authority_service.user.model.CreateUserRequestDto;
import com.example.authority_service.user.model.UpdateUserRequestDto;
import com.example.authority_service.user.model.User;
import com.example.authority_service.user.model.UserDto;
import com.example.authority_service.utils.JWTUtil;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final JWTUtil jwtUtil;

    public UserServiceImpl(UserRepository userRepository, JWTUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public UUID create(CreateUserRequestDto userRequestDto) {
        return userRepository.create(userRequestDto.toRecord());
    }

    @Override
    public void update(UUID id, UpdateUserRequestDto userRequestDto) {
        userRepository.update(id, userRequestDto.toRecord());
    }

    @Override
    public String validateUserLogin(String name, String password) throws Exception {
        Optional<User> user = userRepository.findUserByName(name);

        if (user.isEmpty()) {
            throw new Exception("User not found");
        }

        UserDto userDto = UserDto.fromRecord(user.get());
        if (!userDto.getPassword().equals(password)) {
            throw new Exception("Invalid password");
        }

        return jwtUtil.generateToken(userDto.getId(), userDto.getName());
    }
}
