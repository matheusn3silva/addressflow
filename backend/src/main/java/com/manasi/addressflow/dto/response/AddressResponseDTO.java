package com.manasi.addressflow.dto.response;

public record AddressResponseDTO(
    Long id,
    String zipCode,
    String street,
    String city,
    String state,
    String neighborhood,
    String streetNumber
) {} 
