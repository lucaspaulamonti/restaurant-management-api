package io.github.lucaspaulamonti.restaurantmanagement.controller;

import io.github.lucaspaulamonti.restaurantmanagement.dto.ChangePasswordRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UpdateUserRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UserRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UserResponseDTO;
import io.github.lucaspaulamonti.restaurantmanagement.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
@Tag(name = "Users", description = "User management")
public class UserController {
    private final UserService service;

    @PostMapping
    @Operation(
            summary = "Create a user",
            description = "Creates a user with an address."
    )
    public ResponseEntity<UserResponseDTO> saveUser(@Valid @RequestBody UserRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.saveUser(dto));
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Find a user by ID",
            description = "Returns the user with the given ID."
    )
    public ResponseEntity<UserResponseDTO> findUserById(@PathVariable("id") Long id){
        return ResponseEntity.ok(service.findUserById(id));
    }

    @GetMapping(params = "username")
    @Operation(
            summary = "Find a user by username",
            description = "Returns the user with the exact username."
    )
    public ResponseEntity<UserResponseDTO> findUserByUsername(@RequestParam("username") String username){
        return ResponseEntity.ok(service.findUserByUsername(username));
    }

    @GetMapping(params = {"email", "!username"})
    @Operation(
            summary = "Find a user by email",
            description = "Returns the user with the given email."
    )
    public ResponseEntity<UserResponseDTO> findUserByEmail(@RequestParam("email") String email){
        return ResponseEntity.ok(service.findUserByEmail(email));
    }

    @GetMapping(params = {"name", "!username", "!email"})
    @Operation(
            summary = "Search users by name",
            description = "Returns the users whose name contains the given text."
    )
    public ResponseEntity<List<UserResponseDTO>> findUsersByName(@RequestParam("name") String name){
        return ResponseEntity.ok(service.findUsersByName(name));
    }

    @GetMapping
    @Operation(
            summary = "List all users",
            description = "Returns all users when no filter is given."
    )
    public ResponseEntity<List<UserResponseDTO>> findAllUsers(){
        return ResponseEntity.ok(service.findAllUsers());
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update a user",
            description = "Replaces the data and address of the user with the given ID."
    )
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable("id") Long id, @Valid @RequestBody UpdateUserRequestDTO dto){
        return ResponseEntity.ok(service.updateUser(id, dto));
    }

    @PatchMapping("/{id}/password")
    @Operation(
            summary = "Change a user password",
            description = "Replaces the password of the user with the given ID."
    )
    public ResponseEntity<Void> changePassword(@PathVariable("id") Long id, @RequestBody ChangePasswordRequestDTO dto){
        service.changePassword(id, dto);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete a user",
            description = "Deletes the user with the given ID."
    )
    public ResponseEntity<Void> deleteUserById(@PathVariable("id") Long id){
        service.deleteUserById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
