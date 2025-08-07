package com.example.authority_service.user;

import java.util.UUID;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.authority_service.user.model.CreateUserRequestDto;
import com.example.authority_service.user.model.UpdateUserRequestDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @Operation(summary = "Creates user data.", description = "Adds user masterdata.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Successfully created.")
    })
    public UUID create(@RequestBody @Valid CreateUserRequestDto userRequestDto) {
        // returning created id
        return userService.create(userRequestDto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Updates user data.", description = "Update user masterdata.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Successfully created.")
    })
    public void update(@PathVariable UUID id,
            @RequestBody @Valid UpdateUserRequestDto userRequestDto) {
        userService.update(id, userRequestDto);
    }

    @GetMapping("/validate-user-login")
    @Operation(summary = "Validates user data.", description = "Validates user masterdata.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Successfully created.")
    })
    public String validateUserLogin(@RequestParam String name, String password) throws Exception {
        return userService.validateUserLogin(name, password);
    }

}
