package com.markethub.mapper;

import com.markethub.dto.CategoryRequest;
import com.markethub.dto.CategoryResponse;
import com.markethub.entity.Category;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CategoryMapper {
    public Category toEntity(CategoryRequest r){
        Category category = new Category();
        category.setName(r.getName());
        category.setDescription(r.getDescription());

        return category;
    }

    public CategoryResponse toResponse(Category category){
        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getDescription());
    }

    public List<CategoryResponse> toResponseList(List<Category> categories){
        return categories.stream()
                .map(this::toResponse)
                .toList();
    }
}
