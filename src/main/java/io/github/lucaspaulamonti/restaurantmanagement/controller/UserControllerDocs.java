package io.github.lucaspaulamonti.restaurantmanagement.controller;

import io.github.lucaspaulamonti.restaurantmanagement.dto.ChangePasswordRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UpdateUserRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UserRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UserResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(name = "Users", description = "User management")
public interface UserControllerDocs {

    @Operation(
            summary = "Create a user",
            description = "Creates a user with an address."
    )
    @ApiResponse(responseCode = "201", description = "User created")
    @ApiResponse(
            responseCode = "400",
            description = "Invalid user data",
            content = @Content(
                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class)
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "Username or email already in use",
            content = @Content(
                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class)
            )
    )
    ResponseEntity<UserResponseDTO> saveUser(@Valid UserRequestDTO dto);

    @Operation(
            summary = "Find a user by ID",
            description = "Returns the user with the given ID."
    )
    @ApiResponse(responseCode = "200", description = "User found")
    @ApiResponse(
            responseCode = "404",
            description = "User not found",
            content = @Content(
                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class)
            )
    )
    ResponseEntity<UserResponseDTO> findUserById(Long id);

    @Operation(
            summary = "Find a user by username",
            description = "Returns the user with the exact username."
    )
    ResponseEntity<UserResponseDTO> findUserByUsername(String username);

    @Operation(
            summary = "Find a user by email",
            description = "Returns the user with the given email."
    )
    ResponseEntity<UserResponseDTO> findUserByEmail(String email);

    @Operation(
            summary = "Search users by name",
            description = "Returns the users whose name contains the given text."
    )
    ResponseEntity<List<UserResponseDTO>> findUsersByName(String name);

    @Operation(
            summary = "List all users",
            description = "Returns all users when no filter is given."
    )
    ResponseEntity<List<UserResponseDTO>> findAllUsers();

    @Operation(
            summary = "Update a user",
            description = "Replaces the data and address of the user with the given ID."
    )
    @ApiResponse(responseCode = "200", description = "User updated")
    @ApiResponse(
            responseCode = "400",
            description = "Invalid user data",
            content = @Content(
                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class)
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "User not found",
            content = @Content(
                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class)
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "Username or email already in use",
            content = @Content(
                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class)
            )
    )
    ResponseEntity<UserResponseDTO> updateUser(Long id, @Valid UpdateUserRequestDTO dto);

    @Operation(
            summary = "Change a user password",
            description = "Replaces the password of the user with the given ID."
    )
    @ApiResponse(responseCode = "204", description = "Password changed")
    @ApiResponse(
            responseCode = "400",
            description = "Incorrect current password or invalid new password",
            content = @Content(
                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class)
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "User not found",
            content = @Content(
                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class)
            )
    )
    ResponseEntity<Void> changePassword(Long id, ChangePasswordRequestDTO dto);

    @Operation(
            summary = "Delete a user",
            description = "Deletes the user with the given ID."
    )
    @ApiResponse(responseCode = "204", description = "User deleted")
    @ApiResponse(
            responseCode = "404",
            description = "User not found",
            content = @Content(
                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class)
            )
    )
    ResponseEntity<Void> deleteUserById(Long id);
}
