package com.dnd.manager.controller;

import com.dnd.manager.Dto.UserAuthRequest;
import com.dnd.manager.model.User;
import com.dnd.manager.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/login")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping
    public String login(@Valid @RequestBody UserAuthRequest request) {
        return authService.login(request);
    }
}
