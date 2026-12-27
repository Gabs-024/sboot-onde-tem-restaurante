package com.fiap.ondetemrestaurante.service;

import com.fiap.ondetemrestaurante.dto.CreateUserRequest;
import com.fiap.ondetemrestaurante.dto.UserResponse;
import com.fiap.ondetemrestaurante.entity.User;
import com.fiap.ondetemrestaurante.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse create(CreateUserRequest request) {
        User user = User.builder()
                .name(request.name())
                .email(request.email().toLowerCase(Locale.ROOT))
                .login(request.login())
                .password(passwordEncoder.encode(request.password()))
                .userType(request.userType())
                .address(request.address().toEntity())
                .build();

        return UserResponse.from(userRepository.save(user));
    }
}
