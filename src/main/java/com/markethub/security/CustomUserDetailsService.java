package com.markethub.security;

import com.markethub.entity.User;
import com.markethub.repository.UserRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;


@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public @NonNull UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User was not found"));

        Set<String> rolesNames = user.getRolesNames();
        Set<GrantedAuthority> authorities = new HashSet<>();
        for(String rolesName : rolesNames){
            authorities.add(new SimpleGrantedAuthority("ROLE_"+rolesName));
        }
        return new CustomUserDetails(
                user.getId(),
                user.getPassword(),
                user.getEmail(),
                authorities,
                user.getEnabled());
    }
}
