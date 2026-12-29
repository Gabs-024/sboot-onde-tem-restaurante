package com.fiap.ondetemrestaurante.dto;

import com.fiap.ondetemrestaurante.entity.UserType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(
        @Schema(example = "Maria") @NotBlank @Size(max = 100) String name,
        @Schema(example = "Maria@gmail.com") @NotBlank @Email @Size(max = 255) String email,
        @Schema(example = "Melriene") @NotBlank @Size(max = 50) String login,
        @Schema(example = "12345678") @NotBlank @Size(min = 8, max = 72) String password,
        @Schema(example = "RESTAURANT_OWNER") @NotNull UserType userType,
        @NotNull @Valid AddressDTO address
) {
}