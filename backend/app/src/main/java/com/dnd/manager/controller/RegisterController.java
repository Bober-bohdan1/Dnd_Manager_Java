package com.dnd.manager.controller;

import com.dnd.manager.Dto.UserRegisterRequest;
import com.dnd.manager.model.User;
import com.dnd.manager.service.RegisterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/register")
@RequiredArgsConstructor
public class RegisterController {

    private final RegisterService registerservice;

    @PostMapping
    public ResponseEntity<User> create(@Valid @RequestBody UserRegisterRequest request){
        return registerservice.create(request);
    }
}