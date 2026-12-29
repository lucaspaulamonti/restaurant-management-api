package io.github.lucaspaulamonti.restaurantmanagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AddressRequestDTO {
    @NotBlank(message = "is required")
    @Size(max = 255, message = "must be at most 255 characters")
    @Schema(example = "Main Street")
    private String street;

    @NotBlank(message = "is required")
    @Size(max = 255, message = "must be at most 255 characters")
    @Schema(example = "123")
    private String number;

    @Size(max = 255, message = "must be at most 255 characters")
    @Schema(example = "Apartment 45")
    private String complement;

    @Size(max = 255, message = "must be at most 255 characters")
    @Schema(example = "Downtown")
    private String neighborhood;

    @Size(max = 255, message = "must be at most 255 characters")
    @Schema(example = "Springfield")
    private String city;

    @Size(max = 255, message = "must be at most 255 characters")
    @Schema(example = "Illinois")
    private String state;

    @NotBlank(message = "is required")
    @Size(max = 255, message = "must be at most 255 characters")
    @Schema(example = "United States")
    private String country;

    @Size(max = 255, message = "must be at most 255 characters")
    @Schema(example = "62701")
    private String zipCode;
}
