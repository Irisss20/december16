package com.example.delivery_service.controller;

import com.example.delivery_service.dto.UserDto;
import com.example.delivery_service.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    public record RegisterRequest(
            @NotBlank(message = "Email не может быть пустым")
            @Email(message = "Email должен быть валидным") String email,
            @NotBlank(message = "Имя не может быть пустым") String name,
            @NotBlank(message = "Пароль не может быть пустым") String password
    ) {}

    public record LoginRequest(
            @NotBlank String email,
            @NotBlank String password
    ) {}

    @PostMapping("/register")
    public UserDto register(@RequestBody @Valid RegisterRequest request) {
        return userService.register(request.email(), request.name(), request.password());
    }

    @PostMapping("/login")
    public UserDto login(@RequestBody @Valid LoginRequest request) {
        return userService.authenticate(request.email(), request.password());
    }

    @GetMapping("/{id}")
    public UserDto getUser(@PathVariable Long id) {
        return userService.getUserById(id);
    }
}
