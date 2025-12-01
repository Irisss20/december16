package com.example.delivery_service.service;

import com.example.delivery_service.dto.UserDto;
import com.example.delivery_service.entity.User;
import com.example.delivery_service.exception.ApiException;
import com.example.delivery_service.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public UserDto register(String email, String name, String password) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new ApiException("Email уже зарегистрирован");
        }
        User user = new User();
        user.setEmail(email);
        user.setName(name);
        user.setPassword(password); // простой текст
        user.setRole(User.Role.USER);
        User saved = userRepository.save(user);
        return UserDto.fromEntity(saved);
    }

    public UserDto authenticate(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ApiException("Пользователь не найден"));
        if (!user.getPassword().equals(password)) {
            throw new ApiException("Неверный пароль");
        }
        return UserDto.fromEntity(user);
    }

    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ApiException("Пользователь не найден"));
        return UserDto.fromEntity(user);
    }
}
