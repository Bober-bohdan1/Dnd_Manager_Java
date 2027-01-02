package com.dnd.manager.service;

import com.dnd.manager.dto.PasswordChangeRequest;
import com.dnd.manager.dto.ProfileRequest;
import com.dnd.manager.dto.ProfileResponse;
import com.dnd.manager.mapper.ProfileMapper;
import com.dnd.manager.model.User;
import com.dnd.manager.repository.ProfileRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository repository;
    private final ProfileMapper mapper;
    private final PasswordEncoder encoder;


    public ProfileResponse view(String email){
        User user = repository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));
        ProfileResponse response = mapper.toResponse(user);
        return response;
    }

    public ProfileResponse edit(String email,ProfileRequest request) {
        User user = repository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));
        mapper.updateUser(request,user);
        ProfileResponse response = mapper.toResponse(user);
        return response;
    }

    public ProfileResponse changePassword(String email,PasswordChangeRequest request) {
        User user = repository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));
        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            String password = encoder.encode(request.getPassword());
            mapper.updatePassword(password, user);
            return mapper.toResponse(user);
        }
        throw new IllegalArgumentException("Password cannot be empty");
    }
}
