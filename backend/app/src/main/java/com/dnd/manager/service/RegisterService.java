package com.dnd.manager.service;

import com.dnd.config.PasswordConfig;
import com.dnd.manager.Dto.UserRegisterRequest;
import com.dnd.manager.mapper.UserMapper;
import com.dnd.manager.model.Enum.Role;
import com.dnd.manager.model.User;
import com.dnd.manager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterService{

    private final UserRepository repository;
    private final PasswordConfig passwordConfig;
    private final UserMapper userMapper;


    public User create(UserRegisterRequest request){
        User saveuser = userMapper.toEntity(request);
        saveuser.setPassword(passwordConfig.hash_password(request.getPassword()));
        saveuser.setRole(request.getRole());
        if (saveuser.getRole() == null) {
            saveuser.setRole(Role.PLAYER);
        }

        return repository.save(saveuser);
    }
}