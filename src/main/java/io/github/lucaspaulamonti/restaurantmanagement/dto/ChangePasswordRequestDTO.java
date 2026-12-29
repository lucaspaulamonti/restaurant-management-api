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
public class ChangePasswordRequestDTO {
    @Schema(example = "violet-kettle-orbit-42")
    private String currentPassword;

    @Schema(example = "copper-lantern-meadow-87")
    private String newPassword;
}
