package com.fiap.ondetemrestaurante.dto;

import com.fiap.ondetemrestaurante.entity.Address;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AddressDTO(
        @Schema(example = "Rua das Flores") @NotBlank @Size(max = 150) String street,

        @Schema(example = "187") @NotBlank @Size(max = 10) String number,

        @Schema(example = "Afogados") @NotBlank @Size(max = 100) String district,

        @Schema(example = "Recife") @NotBlank @Size(max = 100) String city
) {

    public Address toEntity() {
        return new Address(street, number, district, city);
    }

    public static AddressDTO from(Address address) {
        return new AddressDTO(address.street(), address.number(), address.district(), address.city());
    }
}