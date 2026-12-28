package com.fiap.ondetemrestaurante.controllers;

import com.fiap.ondetemrestaurante.controllers.doc.AuthApi;
import com.fiap.ondetemrestaurante.dto.LoginRequest;
import com.fiap.ondetemrestaurante.dto.LoginResponse;
import com.fiap.ondetemrestaurante.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController implements AuthApi {

    private final AuthService authService;

    @Override
    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
