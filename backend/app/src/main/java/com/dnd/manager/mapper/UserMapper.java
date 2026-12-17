package com.dnd.manager.mapper;

import com.dnd.manager.Dto.UserRegisterRequest;
import com.dnd.manager.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

     public User toEntity(UserRegisterRequest request){
         User user = new User();
         user.setUsername(request.getUsername());
         user.setName(request.getName());
         user.setEmail(request.getEmail());
         user.setRole(request.getRole());

         return user;
     }
}
