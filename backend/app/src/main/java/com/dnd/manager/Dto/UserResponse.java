package com.dnd.manager.Dto;

import com.dnd.manager.model.Enum.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponse {

    String message;

    Long id;

    String username;

    String name;

    String email;

    Role role;

    String description;

    String avatar;

}
