package com.fiap.ondetemrestaurante.entity;

import jakarta.persistence.Embeddable;

@Embeddable
public record Address(
        String street,
        String number,
        String district,
        String city
) {
}
