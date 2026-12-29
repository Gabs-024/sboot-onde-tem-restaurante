package com.fiap.ondetemrestaurante.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @Schema(example = "Melriene") @NotBlank String login,
        @Schema(example = "12345678") @NotBlank String password
) {
}