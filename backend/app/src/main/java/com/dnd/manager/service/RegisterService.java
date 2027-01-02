package com.dnd.manager.service;


import com.dnd.manager.Dto.UserRegisterRequest;
import com.dnd.manager.Dto.UserResponse;
import com.dnd.manager.mapper.UserMapper;
import com.dnd.manager.model.Enum.Role;
import com.dnd.manager.model.User;
import com.dnd.manager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterService{

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;


    public UserResponse create(UserRegisterRequest request){
        User saveuser = userMapper.toEntity(request);
        saveuser.setPassword(passwordEncoder.encode(request.getPassword()));
        saveuser.setRole(request.getRole());
        if (saveuser.getRole() == null) {
            saveuser.setRole(Role.PLAYER);
        }
        repository.save(saveuser);
        UserResponse response = userMapper.toResponse(saveuser);
        return response;
    }
}