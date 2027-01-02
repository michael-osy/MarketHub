package com.markethub.mapper;

import com.markethub.dto.ProductManagementResponse;
import com.markethub.dto.ProductRequest;
import com.markethub.dto.ProductResponse;
import com.markethub.entity.Product;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.util.List;

@Component
public class ProductMapper {
    public Product toEntity(ProductRequest r){
        Product product = new Product();
        product.setName(r.getName());
        product.setDescription(r.getDescription());
        product.setPrice(r.getPrice());
        product.setStock(r.getStock());
        product.setEnabled(true);

        return product;
    }

    public Product toExistentEntity(ProductRequest r, Product product){
        product.setName(r.getName());
        product.setDescription(r.getDescription());
        product.setPrice(r.getPrice());
        product.setStock(r.getStock());
        product.setUpdatedAt(OffsetDateTime.now());

        return product;
    }

    public ProductResponse toResponse(Product product){
        return new ProductResponse(
                product.getId(),
                product.getSellerProfile().getName(),
                product.getCategory().getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStock());
    }

    public List<ProductResponse> toResponseList(List<Product> products){
        return products.stream()
                .map(this::toResponse)
                .toList();
    }

    public ProductManagementResponse toManagementResponse(Product product){
        return new ProductManagementResponse(
                product.getId(),
                product.getSellerProfile().getName(),
                product.getCategory().getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStock(),
                product.getEnabled(),
                product.getCreatedAt(),
                product.getUpdatedAt());
    }

    public List<ProductManagementResponse> toManagementResponseList(List<Product> products){
        return products.stream()
                .map(this::toManagementResponse)
                .toList();
    }
}
