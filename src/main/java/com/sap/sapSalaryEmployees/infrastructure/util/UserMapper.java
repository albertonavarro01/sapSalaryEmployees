package com.sap.sapSalaryEmployees.infrastructure.util;

import com.openapi.generate.model.ResponseUserDto;
import com.sap.sapSalaryEmployees.domain.model.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface UserMapper {
    /**
     * Maps a ResponseUserDto to a UserEntity.
     * @param request the ResponseUserDto to map
     * @return the mapped UserEntity
     */
    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "ruc", target = "ruc"),
            @Mapping(source = "username", target = "username"),
            @Mapping(source = "password", target = "password"),
            @Mapping(source = "email", target = "email"),
            @Mapping(source = "role", target = "role"),
            @Mapping(source = "enabled", target = "enabled")
    })
    UserEntity requestToUser(ResponseUserDto request);

    /**
     * Maps a UserEntity to a ResponseUserDto.
     * @param user the UserEntity to map
     * @return the mapped ResponseUserDto
     */
    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "ruc", target = "ruc"),
            @Mapping(source = "username", target = "username"),
            @Mapping(source = "password", target = "password"),
            @Mapping(source = "email", target = "email"),
            @Mapping(source = "role", target = "role"),
            @Mapping(source = "enabled", target = "enabled")
    })
    ResponseUserDto userToResponse(UserEntity user);
}

