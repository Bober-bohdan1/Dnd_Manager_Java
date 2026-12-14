package com.dnd.manager.service;

import com.dnd.manager.Dto.UserRegisterRequest;
import com.dnd.manager.config.PasswordConfig;
import com.dnd.manager.model.Enum.Role;
import com.dnd.manager.model.User;
import com.dnd.manager.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegisterService{

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public RegisterService(UserRepository repository, PasswordEncoder passwordEncoder)
    {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }


    public ResponseEntity<User> create(UserRegisterRequest request){
        User user = new User();
        user.setUsername(request.getUsername());
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword( passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        if (user.getRole() == null) {
            user.setRole(Role.player);
        }
        User saveuser = repository.save(user);

        return ResponseEntity.ok(saveuser);
    }
}