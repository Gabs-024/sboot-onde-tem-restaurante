package com.fiap.ondetemrestaurante.dto;

import com.fiap.ondetemrestaurante.entity.UserType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(
        @NotBlank @Size(max = 100) String name,
        @NotBlank @Email @Size(max = 255) String email,
        @NotBlank @Size(max = 50) String login,
        @NotBlank @Size(min = 8, max = 72) String password,
        @NotNull UserType userType,
        @NotNull @Valid AddressDTO address
) {
}