package com.dnd.manager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ProfileRequest {

    public static String DEFAULT_AVATAR = "default-avatar.png";

    @NotBlank
    @Size(min = 1, max = 30)
    String username;

    String avatar = DEFAULT_AVATAR;

    String description;

}
