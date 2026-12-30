package com.markethub.mapper;

import com.markethub.dto.UserRegistrationRequest;
import com.markethub.dto.UserResponse;
import com.markethub.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toEntity(UserRegistrationRequest r){
        User user = new User();
        user.setFirstName(r.getFirstName());
        user.setLastName(r.getLastName());
        user.setEmail(r.getEmail());
        return user;
    }

    public UserResponse toResponse(User user){
        return new UserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getRolesNames());
    }
}
