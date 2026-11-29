package com.manasi.addressflow.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.manasi.addressflow.dto.request.UserRequestDTO;
import com.manasi.addressflow.dto.response.AddressResponseDTO;
import com.manasi.addressflow.dto.response.UserResponseDTO;
import com.manasi.addressflow.model.Address;
import com.manasi.addressflow.model.User;

@Component
public class UserMapper {
    public User toEntity(UserRequestDTO request) {
        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());
        user.setPhoneNumber(request.phoneNumber());
        
        request.addresses().forEach(dto -> {
            Address address = new Address();

            address.setZipCode(dto.zipCode());
            address.setStreet(dto.street());
            address.setCity(dto.city());
            address.setState(dto.state());
            address.setNeighborhood(dto.neighborhood());
            address.setStreetNumber(dto.streetNumber());

            user.addAddress(address);
        });
        
        return user;
    }

    public UserResponseDTO toResponse(User user) {
        List<AddressResponseDTO> addresses = user
            .getAddresses()
            .stream()
            .map(address -> new AddressResponseDTO(
                address.getId(),
                address.getZipCode(),
                address.getStreet(),
                address.getCity(),
                address.getState(),
                address.getNeighborhood(),
                address.getStreetNumber()
            )
        ).toList();

        return new UserResponseDTO(user.getId(), user.getName(), user.getEmail(), user.getPhoneNumber(), addresses);
    }
}
