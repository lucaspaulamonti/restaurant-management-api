package io.github.lucaspaulamonti.restaurantmanagement.controller;

import io.github.lucaspaulamonti.restaurantmanagement.dto.ChangePasswordRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UpdateUserRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UserRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UserResponseDTO;
import io.github.lucaspaulamonti.restaurantmanagement.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class UserController implements UserControllerDocs {
    private final UserService service;

    @Override
    @PostMapping
    public ResponseEntity<UserResponseDTO> saveUser(@Valid @RequestBody UserRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.saveUser(dto));
    }

    @Override
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> findUserById(@PathVariable("id") Long id){
        return ResponseEntity.ok(service.findUserById(id));
    }

    @Override
    @GetMapping(params = "username")
    public ResponseEntity<UserResponseDTO> findUserByUsername(@RequestParam("username") String username){
        return ResponseEntity.ok(service.findUserByUsername(username));
    }

    @Override
    @GetMapping(params = {"email", "!username"})
    public ResponseEntity<UserResponseDTO> findUserByEmail(@RequestParam("email") String email){
        return ResponseEntity.ok(service.findUserByEmail(email));
    }

    @Override
    @GetMapping(params = {"name", "!username", "!email"})
    public ResponseEntity<List<UserResponseDTO>> findUsersByName(@RequestParam("name") String name){
        return ResponseEntity.ok(service.findUsersByName(name));
    }

    @Override
    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> findAllUsers(){
        return ResponseEntity.ok(service.findAllUsers());
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable("id") Long id, @Valid @RequestBody UpdateUserRequestDTO dto){
        return ResponseEntity.ok(service.updateUser(id, dto));
    }

    @Override
    @PatchMapping("/{id}/password")
    public ResponseEntity<Void> changePassword(@PathVariable("id") Long id, @RequestBody ChangePasswordRequestDTO dto){
        service.changePassword(id, dto);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable("id") Long id){
        service.deleteUserById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
