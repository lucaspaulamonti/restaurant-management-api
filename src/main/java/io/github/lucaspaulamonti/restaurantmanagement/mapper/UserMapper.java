package io.github.lucaspaulamonti.restaurantmanagement.mapper;

import io.github.lucaspaulamonti.restaurantmanagement.dto.UpdateUserRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UserRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UserResponseDTO;
import io.github.lucaspaulamonti.restaurantmanagement.exception.InvalidUserTypeException;
import io.github.lucaspaulamonti.restaurantmanagement.entity.UserType;
import io.github.lucaspaulamonti.restaurantmanagement.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.Arrays;
import java.util.List;

@Mapper(componentModel = "spring", uses = AddressMapper.class)
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    UserEntity forUserEntity(UserRequestDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateUserEntity(UpdateUserRequestDTO dto, @MappingTarget UserEntity entity);

    UserResponseDTO forResponseDTO(UserEntity entity);
    List<UserResponseDTO> forListUserResponseDTO(List<UserEntity> list);

    default UserType toUserType(String value) {
        return Arrays.stream(UserType.values())
                .filter(type -> type.name().equals(value))
                .findFirst()
                .orElseThrow(() -> new InvalidUserTypeException(value));
    }
}
