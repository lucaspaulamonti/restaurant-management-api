package io.github.lucaspaulamonti.restaurantmanagement.controller;

import io.github.lucaspaulamonti.restaurantmanagement.dto.ChangePasswordRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UpdateUserRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UserRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UserResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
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
                    schema = @Schema(implementation = ProblemDetail.class),
                    examples = {
                            @ExampleObject(
                                    name = "Invalid fields",
                                    value = """
                                            {"title": "Bad Request", "status": 400, "detail": "Invalid request", "errors": [{"field": "email", "message": "must be a valid email"}]}
                                            """
                            ),
                            @ExampleObject(
                                    name = "Invalid user type",
                                    value = """
                                            {"title": "Bad Request", "status": 400, "detail": "Invalid user type: ADMIN"}
                                            """
                            ),
                            @ExampleObject(
                                    name = "Password too short",
                                    value = """
                                            {"title": "Bad Request", "status": 400, "detail": "Password must be at least 15 characters"}
                                            """
                            ),
                            @ExampleObject(
                                    name = "Password too long",
                                    value = """
                                            {"title": "Bad Request", "status": 400, "detail": "Password must be at most 72 bytes"}
                                            """
                            ),
                            @ExampleObject(
                                    name = "Common password",
                                    value = """
                                            {"title": "Bad Request", "status": 400, "detail": "Password is too common or matches your username or email"}
                                            """
                            )
                    }
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "Username or email already in use",
            content = @Content(
                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class),
                    examples = {
                            @ExampleObject(
                                    name = "Username already in use",
                                    value = """
                                            {"title": "Conflict", "status": 409, "detail": "Username already registered: john.doe"}
                                            """
                            ),
                            @ExampleObject(
                                    name = "Email already in use",
                                    value = """
                                            {"title": "Conflict", "status": 409, "detail": "Email already registered: john.doe@example.com"}
                                            """
                            )
                    }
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
                    schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(
                            value = """
                                    {"title": "Not Found", "status": 404, "detail": "User not found with id: 99"}
                                    """
                    )
            )
    )
    ResponseEntity<UserResponseDTO> findUserById(Long id);

    @Operation(
            summary = "Find users",
            description = "Returns the users matching all the given filters, or all users when no filter is given. Username and email match exactly, name matches partially."
    )
    @ApiResponse(responseCode = "200", description = "List of matching users, empty when there are none")
    ResponseEntity<List<UserResponseDTO>> findUsers(String username, String email, String name);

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
                    schema = @Schema(implementation = ProblemDetail.class),
                    examples = {
                            @ExampleObject(
                                    name = "Invalid fields",
                                    value = """
                                            {"title": "Bad Request", "status": 400, "detail": "Invalid request", "errors": [{"field": "email", "message": "must be a valid email"}]}
                                            """
                            ),
                            @ExampleObject(
                                    name = "Invalid user type",
                                    value = """
                                            {"title": "Bad Request", "status": 400, "detail": "Invalid user type: ADMIN"}
                                            """
                            )
                    }
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "User not found",
            content = @Content(
                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(
                            value = """
                                    {"title": "Not Found", "status": 404, "detail": "User not found with id: 99"}
                                    """
                    )
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "Username or email already in use",
            content = @Content(
                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class),
                    examples = {
                            @ExampleObject(
                                    name = "Username already in use",
                                    value = """
                                            {"title": "Conflict", "status": 409, "detail": "Username already registered: john.doe"}
                                            """
                            ),
                            @ExampleObject(
                                    name = "Email already in use",
                                    value = """
                                            {"title": "Conflict", "status": 409, "detail": "Email already registered: john.doe@example.com"}
                                            """
                            )
                    }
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
                    schema = @Schema(implementation = ProblemDetail.class),
                    examples = {
                            @ExampleObject(
                                    name = "Incorrect current password",
                                    value = """
                                            {"title": "Bad Request", "status": 400, "detail": "Current password is incorrect"}
                                            """
                            ),
                            @ExampleObject(
                                    name = "Missing new password",
                                    value = """
                                            {"title": "Bad Request", "status": 400, "detail": "Password is required"}
                                            """
                            ),
                            @ExampleObject(
                                    name = "Password too short",
                                    value = """
                                            {"title": "Bad Request", "status": 400, "detail": "Password must be at least 15 characters"}
                                            """
                            ),
                            @ExampleObject(
                                    name = "Password too long",
                                    value = """
                                            {"title": "Bad Request", "status": 400, "detail": "Password must be at most 72 bytes"}
                                            """
                            ),
                            @ExampleObject(
                                    name = "Common password",
                                    value = """
                                            {"title": "Bad Request", "status": 400, "detail": "Password is too common or matches your username or email"}
                                            """
                            ),
                            @ExampleObject(
                                    name = "Same password",
                                    value = """
                                            {"title": "Bad Request", "status": 400, "detail": "New password must be different from the current password"}
                                            """
                            )
                    }
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "User not found",
            content = @Content(
                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(
                            value = """
                                    {"title": "Not Found", "status": 404, "detail": "User not found with id: 99"}
                                    """
                    )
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
                    schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(
                            value = """
                                    {"title": "Not Found", "status": 404, "detail": "User not found with id: 99"}
                                    """
                    )
            )
    )
    ResponseEntity<Void> deleteUserById(Long id);
}
