package com.manasi.addressflow.dto.request;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public record UserRequestDTO (
    @NotBlank @Size(max = 100) String name,
    
    @NotBlank @Size(max = 150) @Email String email,

    @NotBlank 
    @Pattern(regexp = "\\d{10,11}", message = "Telefone deve ter DDD e número")
    String phoneNumber,

    @NotEmpty List<@Valid AddressRequestDTO> addresses
) {
    public UserRequestDTO {
        if (phoneNumber != null) {
            phoneNumber = phoneNumber.replaceAll("[\\s()-]", "");
        }
    }
}
