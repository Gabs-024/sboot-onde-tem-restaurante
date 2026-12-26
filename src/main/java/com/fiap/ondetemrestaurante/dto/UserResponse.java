package com.fiap.ondetemrestaurante.dto;

import com.fiap.ondetemrestaurante.entity.User;
import com.fiap.ondetemrestaurante.entity.UserType;

import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String name,
        String email,
        String login,
        UserType userType,
        AddressDTO address,
        LocalDateTime lastModifiedAt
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