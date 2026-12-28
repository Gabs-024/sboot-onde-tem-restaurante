package com.fiap.ondetemrestaurante.dto;

import com.fiap.ondetemrestaurante.entity.User;
import com.fiap.ondetemrestaurante.entity.UserType;

public record LoginResponse(
        Long userId,
        String name,
        UserType userType
) {

    public static LoginResponse from(User user) {
        return new LoginResponse(user.getId(), user.getName(), user.getUserType());
    }
}
