package com.manasi.addressflow.dto.request;

import jakarta.validation.constraints.*;

public record AddressRequestDTO(
    @NotBlank 
    @Pattern(regexp = "\\d{8}", message = "CEP inválido")
    String zipCode,

    @NotBlank @Size(max = 100) String street,
    @NotBlank @Size(max = 50) String city,
    
    @NotBlank 
    @Pattern(regexp = "[A-Za-z]{2}", message = "UF deve ter 2 letras") 
    String state,

    @NotBlank @Size(max = 50) String neighborhood,
    @NotBlank @Size(max = 50) String streetNumber
) {
    public AddressRequestDTO {
        if (zipCode != null && zipCode.matches("\\d{5}-\\d{3}")) {
            zipCode = zipCode.replace("-", "");
        }
    }
} 
