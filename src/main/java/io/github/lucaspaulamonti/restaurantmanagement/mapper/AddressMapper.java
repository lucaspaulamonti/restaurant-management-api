package io.github.lucaspaulamonti.restaurantmanagement.mapper;

import io.github.lucaspaulamonti.restaurantmanagement.dto.AddressRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.AddressResponseDTO;
import io.github.lucaspaulamonti.restaurantmanagement.entity.AddressEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AddressMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    AddressEntity forAddressEntity(AddressRequestDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateAddressEntity(AddressRequestDTO dto, @MappingTarget AddressEntity entity);

    AddressResponseDTO forResponseDTO(AddressEntity entity);
}
