package com.dnd.manager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class PasswordChangeRequest {

    @NotBlank
    @Size(min = 8, max = 30)
    String password;

}
