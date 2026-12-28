package io.github.lucaspaulamonti.restaurantmanagement.controller;

import io.github.lucaspaulamonti.restaurantmanagement.dto.LoginRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.LoginResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Authentication", description = "User authentication")
public interface AuthControllerDocs {

    @Operation(
            summary = "Log in",
            description = "Validates the username and password and returns the authenticated user."
    )
    ResponseEntity<LoginResponseDTO> login(LoginRequestDTO dto);
}
