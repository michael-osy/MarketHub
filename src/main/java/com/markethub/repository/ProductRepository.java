package com.markethub.repository;

import com.markethub.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findAllBySellerProfileId(Long sellerProfileId);

    List<Product> findAllByCategoryId(Long categoryId);
}
