package org.example.mapper;

import org.example.dto.UserRequestDto;
import org.example.dto.UserResponseDto;
import org.example.dto.UserUpdateDto;
import org.example.model.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

// @Mapper(componentModel = "spring")
// public interface UserMapper {

//     @Mapping(target = "id", ignore = true)
//     User toEntity(UserRequestDto dto);

//     UserResponseDto toDto(User user);

//     @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
//     void updateUserFromDto(UserUpdateDto dto, @MappingTarget User user);
    
// }


@Mapper(componentModel = "spring")
public interface UserMapper{
    UserResponseDto toDto(User user);

    @Mapping(target = "id", ignore = true)
    User toEntity(UserRequestDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUserFromDto(UserUpdateDto dto, @MappingTarget User user);

}