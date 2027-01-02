package com.markethub.dto;



import java.math.BigDecimal;

public class ProductResponse {
    private final long id;

    private final String sellerName;

    private final Long categoryId;

    private final String name;

    private final String description;

    private final BigDecimal price;

    private final int stock;

    public ProductResponse(long id, String sellerName, Long categoryId, String name, String description, BigDecimal price, int stock) {
        this.id = id;
        this.sellerName = sellerName;
        this.categoryId = categoryId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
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
}
