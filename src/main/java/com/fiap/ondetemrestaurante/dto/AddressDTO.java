package com.fiap.ondetemrestaurante.dto;

import com.fiap.ondetemrestaurante.entity.Address;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AddressDTO(
        @NotBlank @Size(max = 150) String street,
        @NotBlank @Size(max = 10) String number,
        @NotBlank @Size(max = 100) String district,
        @NotBlank @Size(max = 100) String city
) {

    public Address toEntity() {
        return new Address(street, number, district, city);
    }

    public static AddressDTO from(Address address) {
        return new AddressDTO(address.street(), address.number(), address.district(), address.city());
    }
}