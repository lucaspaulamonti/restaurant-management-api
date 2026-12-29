package io.github.lucaspaulamonti.restaurantmanagement.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddressResponseDTO {
    @JsonProperty(required = true)
    @Schema(example = "Main Street")
    private String street;

    @JsonProperty(required = true)
    @Schema(example = "123")
    private String number;

    @Schema(example = "Apartment 45")
    private String complement;

    @Schema(example = "Downtown")
    private String neighborhood;

    @Schema(example = "Springfield")
    private String city;

    @Schema(example = "Illinois")
    private String state;

    @JsonProperty(required = true)
    @Schema(example = "United States")
    private String country;

    @Schema(example = "62701")
    private String zipCode;
}
