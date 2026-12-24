package com.dnd.manager.mapper;

import com.dnd.manager.Dto.ProfileRequest;
import com.dnd.manager.Dto.ProfileResponse;
import com.dnd.manager.Dto.UserResponse;
import com.dnd.manager.model.User;
import com.dnd.manager.repository.ProfileRepository;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProfileMapper {

    ProfileResponse toResponse(User user);

    User toEntity(ProfileRequest request);
}
