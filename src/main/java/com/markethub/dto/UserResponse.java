package com.markethub.dto;

import java.util.Set;

public class UserResponse {

    private final Long id;

    private final String firstName;

    private final String lastName;

    private final String email;

    private final Set<String> roles;

    public UserResponse(Long id, String firstName, String lastName, String email, Set<String> roles){
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.roles = Set.copyOf(roles);
    }


    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public Set<String> getRoles() {
        return roles;
    }
}
