package com.fiap.ondetemrestaurante.service;

import com.fiap.ondetemrestaurante.dto.LoginRequest;
import com.fiap.ondetemrestaurante.dto.LoginResponse;
import com.fiap.ondetemrestaurante.entity.User;
import com.fiap.ondetemrestaurante.entity.UserType;
import com.fiap.ondetemrestaurante.exception.InvalidCredentialsException;
import com.fiap.ondetemrestaurante.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;

    @Test
    void shouldLoginWithValidCredentials() {
        when(userRepository.findByLogin("ana.silva")).thenReturn(Optional.of(user()));
        when(passwordEncoder.matches("senha1234", "hash")).thenReturn(true);

        LoginResponse response = authService.login(new LoginRequest("ana.silva", "senha1234"));

        assertThat(response.userId()).isEqualTo(1L);
        assertThat(response.userType()).isEqualTo(UserType.CUSTOMER);
    }

    @Test
    void shouldRejectWrongPassword() {
        when(userRepository.findByLogin("ana.silva")).thenReturn(Optional.of(user()));
        when(passwordEncoder.matches("errada", "hash")).thenReturn(false);

        assertThatThrownBy(() -> authService.login(new LoginRequest("ana.silva", "errada")))
                .isInstanceOf(InvalidCredentialsException.class)
                .hasMessage("Login e/ou senha inválidos");
    }

    @Test
    void shouldRejectUnknownLogin() {
        when(userRepository.findByLogin("ninguem")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authService.login(new LoginRequest("ninguem", "senha1234")))
                .isInstanceOf(InvalidCredentialsException.class)
                .hasMessage("Login e/ou senha inválidos");
    }

    private User user() {
        return User.builder()
                .id(1L)
                .name("Ana Silva")
                .login("ana.silva")
                .password("hash")
                .userType(UserType.CUSTOMER)
                .build();
    }
}