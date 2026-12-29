package com.fiap.ondetemrestaurante.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ChangePasswordRequest(
        @Schema(example = "12345678") @NotBlank String currentPassword,
        @Schema(example = "244466666") @NotBlank @Size(min = 8, max = 72) String newPassword
) {
}