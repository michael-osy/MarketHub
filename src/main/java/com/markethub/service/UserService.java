package com.markethub.service;

import com.markethub.dto.UserRegistrationRequest;
import com.markethub.dto.UserResponse;
import com.markethub.entity.Role;
import com.markethub.entity.User;
import com.markethub.exception.EmailAlreadyExistsException;
import com.markethub.mapper.UserMapper;
import com.markethub.repository.RoleRepository;
import com.markethub.repository.UserRepository;
import com.markethub.security.CustomUserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class UserService {
    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    private final UserMapper mapper;

    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder,
                       UserMapper mapper) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.mapper = mapper;
    }

    @Transactional
    public UserResponse registerUser(UserRegistrationRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email is already registered");
        }
        User user = mapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEnabled(true);
        Role role = roleRepository
                .findByName("BUYER")
                .orElseThrow(() -> new IllegalStateException("Role BUYER is not found"));
        user.addRole(role);

        userRepository.save(user);

        return mapper.toResponse(user);
    }

    @Transactional(readOnly = true)
    public UserResponse getCurrentUser(Authentication auth){
        CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();
        User user = userRepository.findById(userDetails.getUserId())
                .orElseThrow(() -> new UsernameNotFoundException("User was not found"));
        return mapper.toResponse(user);
    }
}
