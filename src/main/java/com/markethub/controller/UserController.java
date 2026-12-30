package com.markethub.controller;

import com.markethub.dto.UserRegistrationRequest;
import com.markethub.dto.UserResponse;
import com.markethub.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(@Valid @RequestBody UserRegistrationRequest request){
        return userService.registerUser(request);
    }

    @GetMapping("/me")
    public UserResponse showCurrentUser(Authentication auth){
        return userService.getCurrentUser(auth);
    }
}
