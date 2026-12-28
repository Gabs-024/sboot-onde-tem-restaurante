package com.fiap.ondetemrestaurante.dto;

import com.fiap.ondetemrestaurante.entity.User;
import com.fiap.ondetemrestaurante.entity.UserType;
import io.swagger.v3.oas.annotations.media.Schema;

public record LoginResponse(
        @Schema(example = "1") Long userId,
        @Schema(example = "Maria") String name,
        @Schema(example = "RESTAURANT_OWNER") UserType userType
) {

    public static LoginResponse from(User user) {
        return new LoginResponse(user.getId(), user.getName(), user.getUserType());
    }
}
