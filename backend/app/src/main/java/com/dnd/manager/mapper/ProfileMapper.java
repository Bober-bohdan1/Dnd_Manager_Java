package com.dnd.manager.mapper;

import com.dnd.manager.dto.PasswordChangeRequest;
import com.dnd.manager.dto.ProfileRequest;
import com.dnd.manager.dto.ProfileResponse;
import com.dnd.manager.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProfileMapper {

    ProfileResponse toResponse(User user);

    User toEntity(ProfileRequest request);

    void updateUser(ProfileRequest request, @MappingTarget User user);

    void updatePassword(String password, @MappingTarget User user);
}
