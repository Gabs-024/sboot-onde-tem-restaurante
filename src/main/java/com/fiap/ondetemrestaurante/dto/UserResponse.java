package com.fiap.ondetemrestaurante.dto;

import com.fiap.ondetemrestaurante.entity.User;
import com.fiap.ondetemrestaurante.entity.UserType;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public record UserResponse(
        @Schema(example = "1") Long id,
        @Schema(example = "Maria") String name,
        @Schema(example = "maria@gmail.com") String email,
        @Schema(example = "Melriene") String login,
        @Schema(example = "RESTAURANT_OWNER") UserType userType,
        AddressDTO address,
        @Schema(example = "2026-12-28T10:30:00") LocalDateTime lastModifiedAt
) {

    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getLogin(),
                user.getUserType(),
                AddressDTO.from(user.getAddress()),
                user.getLastModifiedAt()
        );
    }
}