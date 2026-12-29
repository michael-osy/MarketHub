package com.markethub.dto;


import jakarta.validation.constraints.*;

public class UserRegistrationRequest {

    @Size(min = 2, max = 100, message = "First name is not valid")
    @NotBlank(message = "First name cannot be empty")
    private String firstName;

    @Size(min = 2, max = 100, message = "Last name is not valid")
    @NotBlank(message = "Last name cannot be empty")
    private String lastName;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email cannot be empty")
    @Size(max = 255, message = "Email is too long")
    private String email;

    @Size(min = 8, message = "Password is too short")
    @NotBlank(message = "Password cannot be empty")
    private String password;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
