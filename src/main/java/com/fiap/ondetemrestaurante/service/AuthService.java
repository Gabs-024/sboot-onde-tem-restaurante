package com.fiap.ondetemrestaurante.service;

import com.fiap.ondetemrestaurante.dto.LoginRequest;
import com.fiap.ondetemrestaurante.dto.LoginResponse;
import com.fiap.ondetemrestaurante.exception.InvalidCredentialsException;
import com.fiap.ondetemrestaurante.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {
        return userRepository.findByLogin(request.login())
                .filter(user -> passwordEncoder.matches(request.password(), user.getPassword()))
                .map(LoginResponse::from)
                .orElseThrow(InvalidCredentialsException::new);
    }
}