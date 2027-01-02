package com.markethub.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public class ProductManagementResponse {
    private final long id;

    private final String sellerName;

    private final Long categoryId;

    private final String name;

    private final String description;

    private final BigDecimal price;

    private final int stock;

    private final boolean enabled;

    private final OffsetDateTime createdAt;

    private final OffsetDateTime updatedAt;

    public ProductManagementResponse(long id, String sellerName, Long categoryId, String name, String description, BigDecimal price, int stock, boolean enabled, OffsetDateTime createdAt, OffsetDateTime updatedAt) {
        this.id = id;
        this.sellerName = sellerName;
        this.categoryId = categoryId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.enabled = enabled;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public long getId() {
        return id;
    }

    public String getSellerName() {
        return sellerName;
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

    public int getStock() {
        return stock;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public boolean isEnabled() {
        return enabled;
    }
}

