package com.markethub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CategoryRequest {

    @Size(max = 50)
    @NotBlank(message = "Name cannot be empty")
    private final String name;

    private final String description;

    public CategoryRequest(String name, String description) {
        this.name = name;
        this.description = description;
    }


    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
