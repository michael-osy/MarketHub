package com.markethub.dto;


import jakarta.validation.constraints.*;
import java.math.BigDecimal;


public class ProductRequest {

    @NotNull(message = "Field \"category\" cannot be empty")
    private final Long categoryId;

    @Size(max = 200, message = "Name is too long")
    @NotBlank(message = "Name cannot be empty")
    private final String name;

    @Size(max = 1000, message = "Description is too long")
    private final String description;

    @NotNull(message = "Price cannot be null")
    @Positive(message = "Price must be positive")
    private final BigDecimal price;

    @NotNull(message = "Stock cannot be null")
    @PositiveOrZero(message = "Stock cannot be negative")
    private final Integer stock;

    public ProductRequest(Long categoryId, String name, String description, BigDecimal price, Integer stock) {
        this.categoryId = categoryId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getStock() {
        return stock;
    }
}
