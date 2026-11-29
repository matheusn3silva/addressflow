package com.manasi.addressflow.dto.response;

import java.util.List;

public record UserResponseDTO(
    Long id,
    String name,
    String email,
    String phoneNumber,
    List<AddressResponseDTO> addresses 
) {}
