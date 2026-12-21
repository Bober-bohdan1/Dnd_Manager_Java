package com.dnd.manager.mapper;

import com.dnd.manager.Dto.UserRegisterRequest;
import com.dnd.manager.Dto.UserResponse;
import com.dnd.manager.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "role", ignore = true)
    @Mapping(target = "password", ignore = true)
    User toEntity(UserRegisterRequest  request);

    UserResponse toResponse(User user);
}
