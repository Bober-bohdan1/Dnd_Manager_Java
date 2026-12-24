package com.dnd.manager.service;

import com.dnd.manager.Dto.ProfileRequest;
import com.dnd.manager.Dto.ProfileResponse;
import com.dnd.manager.mapper.ProfileMapper;
import com.dnd.manager.model.User;
import com.dnd.manager.repository.ProfileRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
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
        updateAvatar(user,request);
        updateDescription(user,request);
        updateUsername(user,request);
        updatePassword(user,request);
        ProfileResponse response = mapper.toResponse(user);
        return response;
    }

    public void updateAvatar(User user,ProfileRequest request){
        user.setAvatar(request.getAvatar());
        repository.save(user);
    }
    public void updateUsername(User user,ProfileRequest request){
        user.setUsername(request.getUsername());
        repository.save(user);
    }
    public void updatePassword(User user,ProfileRequest request){
        user.setPassword(encoder.encode(request.getPassword()));
        repository.save(user);
    }
    public void updateDescription(User user,ProfileRequest request){
        user.setDescription(request.getDescription());
        repository.save(user);
    }
}
