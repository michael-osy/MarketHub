package com.markethub.dto;


import jakarta.validation.constraints.*;

public class UserRegistrationRequest {

    @Size(min = 2, max = 100, message = "First name is not valid")
    @NotBlank(message = "First name cannot be empty")
    private final String firstName;

    @Size(min = 2, max = 100, message = "Last name is not valid")
    @NotBlank(message = "Last name cannot be empty")
    private final String lastName;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email cannot be empty")
    @Size(max = 255, message = "Email is too long")
    private final String email;

    @Size(min = 8, message = "Password is too short")
    @NotBlank(message = "Password cannot be empty")
    private final String password;

    public UserRegistrationRequest(String firstName, String lastName, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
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

    public String getPassword() {
        return password;
    }
}
