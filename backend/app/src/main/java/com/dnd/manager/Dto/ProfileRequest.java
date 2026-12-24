package com.dnd.manager.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfileRequest {

    @NotBlank
    @Size(min = 1, max = 30)
    String username;

    @NotBlank
    @Size(min = 8, max = 30)
    String password;

    String avatar = "default-avatar.png";

    String description;

}
