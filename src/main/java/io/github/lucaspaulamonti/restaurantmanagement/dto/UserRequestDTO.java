package io.github.lucaspaulamonti.restaurantmanagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDTO {
    @NotBlank(message = "is required")
    @Schema(example = "CUSTOMER")
    private String userType;

    @NotBlank(message = "is required")
    @Size(max = 255, message = "must be at most 255 characters")
    @Schema(example = "John Doe")
    private String name;

    @NotBlank(message = "is required")
    @Size(max = 255, message = "must be at most 255 characters")
    @Schema(example = "john.doe")
    private String username;

    @NotBlank(message = "is required")
    @Email(message = "must be a valid email")
    @Size(max = 255, message = "must be at most 255 characters")
    @Schema(example = "john.doe@example.com")
    private String email;

    @NotBlank(message = "is required")
    @Schema(example = "violet-kettle-orbit-42")
    private String password;

    @NotNull(message = "is required")
    @Valid
    private AddressRequestDTO address;
}
