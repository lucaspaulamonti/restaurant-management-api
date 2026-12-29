package io.github.lucaspaulamonti.restaurantmanagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequestDTO {
    @Schema(example = "john.doe")
    private String username;

    @Schema(example = "violet-kettle-orbit-42")
    private String password;
}
