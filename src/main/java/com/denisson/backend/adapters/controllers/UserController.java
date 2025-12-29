package com.denisson.backend.adapters.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.denisson.backend.adapters.dtos.user.LoginRequestDTO;
import com.denisson.backend.adapters.dtos.user.RegisterRequestDTO;
import com.denisson.backend.adapters.dtos.user.UserResponseDTO;
import com.denisson.backend.application.dtos.LoginDTO;
import com.denisson.backend.application.dtos.RegisterUserDTO;
import com.denisson.backend.application.useCases.user.LoginUseCase;
import com.denisson.backend.application.useCases.user.RegisterUserUseCase;
import com.denisson.backend.domain.entities.User;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("auth")
public class UserController {

    private final LoginUseCase loginUseCase;
    private final RegisterUserUseCase registerUserUseCase;

    public UserController(LoginUseCase loginUseCase, RegisterUserUseCase registerUserUseCase) {
        this.loginUseCase = loginUseCase;
        this.registerUserUseCase = registerUserUseCase;
    }

    @PostMapping("register")
    public UserResponseDTO register(@RequestBody @Valid RegisterRequestDTO dto) {
        RegisterUserDTO registerUserDTO = new RegisterUserDTO(
            dto.name(),
            dto.login(),
            dto.password(),
            dto.role()
        );

        User user = registerUserUseCase.execute(registerUserDTO);

        return new UserResponseDTO(
            user.getId(),
            user.getName(),
            user.getLogin(),
            user.getRole()
        );
    }

    @PostMapping("login")
    public UserResponseDTO login(@RequestBody @Valid LoginRequestDTO dto) {

        LoginDTO loginDto = new LoginDTO(
            dto.login(),
            dto.password()
        );

        User user = loginUseCase.execute(loginDto);

        return new UserResponseDTO(
            user.getId(),
            user.getName(),
            user.getLogin(),
            user.getRole()
        );
    }
    
    
    
}
