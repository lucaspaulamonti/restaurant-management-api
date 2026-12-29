package io.github.lucaspaulamonti.restaurantmanagement.controller;

import io.github.lucaspaulamonti.restaurantmanagement.dto.LoginRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.LoginResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;

@Tag(name = "Authentication", description = "User authentication")
public interface AuthControllerDocs {

    @Operation(
            summary = "Log in",
            description = "Validates the username and password and returns the authenticated user."
    )
    @ApiResponse(responseCode = "200", description = "User authenticated")
    @ApiResponse(
            responseCode = "401",
            description = "Invalid username or password",
            content = @Content(
                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(
                            value = """
                                    {"title": "Unauthorized", "status": 401, "detail": "Invalid username or password"}
                                    """
                    )
            )
    )
    ResponseEntity<LoginResponseDTO> login(LoginRequestDTO dto);
}
