package com.dnd.manager.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ProfileResponse {

    Long id;
    String username;
    String name;
    String email;
    String role;
    String avatar;
    String description;
    String message;
}
