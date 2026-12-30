package com.markethub.service;

import com.markethub.dto.LoginRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.security.web.authentication.session.SessionAuthenticationStrategy;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.security.web.csrf.CsrfAuthenticationStrategy;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;

    private final SecurityContextRepository repository;

    private final SessionAuthenticationStrategy strategy;

    private final CsrfAuthenticationStrategy csrfStrategy;

    private final SecurityContextLogoutHandler handler;

    public AuthService(AuthenticationManager authenticationManager,
                       SecurityContextRepository repository,
                       @Qualifier("sessionAuthenticationStrategy")
                       SessionAuthenticationStrategy strategy,
                       CsrfAuthenticationStrategy csrfStrategy,
                       SecurityContextLogoutHandler handler) {
        this.authenticationManager = authenticationManager;
        this.repository = repository;
        this.strategy = strategy;
        this.csrfStrategy = csrfStrategy;
        this.handler = handler;
    }

    public void login(LoginRequest loginRequest, HttpServletRequest request, HttpServletResponse response){
        Authentication auth = authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                loginRequest.getEmail(),
                                loginRequest.getPassword()));

        strategy.onAuthentication(auth, request, response);
        csrfStrategy.onAuthentication(auth, request, response);

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(auth);
        SecurityContextHolder.setContext(context);
        repository.saveContext(context, request, response);
    }

    public void logout(HttpServletRequest request, HttpServletResponse response, Authentication auth){
        handler.logout(request, response, auth);
    }
}
