package io.github.lucaspaulamonti.restaurantmanagement.dto;

import io.github.lucaspaulamonti.restaurantmanagement.entity.UserType;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponseDTO {
    @JsonProperty(required = true)
    @Schema(example = "1")
    private Long id;

    @JsonProperty(required = true)
    @Schema(example = "CUSTOMER")
    private UserType userType;

    @JsonProperty(required = true)
    @Schema(example = "John Doe")
    private String name;

    @JsonProperty(required = true)
    @Schema(example = "john.doe")
    private String username;

    @JsonProperty(required = true)
    @Schema(example = "john.doe@example.com")
    private String email;

    @JsonProperty(required = true)
    private AddressResponseDTO address;

    @JsonProperty(required = true)
    @Schema(example = "2026-01-15T14:30:00Z")
    private Instant createdAt;

    @JsonProperty(required = true)
    @Schema(example = "2026-01-15T14:30:00Z")
    private Instant updatedAt;
}
