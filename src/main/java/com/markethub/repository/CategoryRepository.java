package com.markethub.repository;

import com.markethub.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findAllByEnabled(boolean enabled);

    Optional<Category> findByIdAndEnabled(Long id, boolean enabled);

    boolean existsByName(String name);
}
