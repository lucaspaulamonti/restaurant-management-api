package io.github.lucaspaulamonti.restaurantmanagement.controller;

import io.github.lucaspaulamonti.restaurantmanagement.dto.LoginRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.LoginResponseDTO;
import io.github.lucaspaulamonti.restaurantmanagement.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "User authentication")
public class AuthController {
    private final AuthService service;

    @PostMapping("/login")
    @Operation(
            summary = "Log in",
            description = "Validates the username and password and returns the authenticated user."
    )
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO dto){
        return ResponseEntity.ok(service.login(dto));
    }
}
