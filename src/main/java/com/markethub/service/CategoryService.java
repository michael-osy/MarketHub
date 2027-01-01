package com.markethub.service;

import com.markethub.dto.CategoryRequest;
import com.markethub.dto.CategoryResponse;
import com.markethub.entity.Category;
import com.markethub.exception.CategoryAlreadyExistsException;
import com.markethub.exception.CategoryNotFoundException;
import com.markethub.mapper.CategoryMapper;
import com.markethub.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
public class CategoryService {
    private final CategoryRepository repository;

    private final CategoryMapper mapper;

    public CategoryService(CategoryRepository repository, CategoryMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<CategoryResponse> getAllEnabledCategories() {
        List<Category> categories = repository.findAllByEnabled(true);
        return mapper.toResponseList(categories);
    }

    @Transactional(readOnly = true)
    public CategoryResponse getEnabledCategory(Long id){
        return mapper.toResponse(repository.findByIdAndEnabled(id, true)
                .orElseThrow(() -> new CategoryNotFoundException("Category with id: "+ id +" was not found")));
    }

    @Transactional
    public CategoryResponse createCategory(CategoryRequest request) {
        if(repository.existsByName(request.getName())){
            throw new CategoryAlreadyExistsException("Category name exists already");
        }
        Category category = mapper.toEntity(request);
        repository.save(category);
        return mapper.toResponse(category);
    }

    @Transactional
    public CategoryResponse updateCategory(Long id, CategoryRequest request) {
        Category category = repository.findByIdAndEnabled(id, true)
                .orElseThrow(() -> new CategoryNotFoundException("Category with id: "+ id +" was not found"));
        String currentName = category.getName();
        String currentDesc = category.getDescription();
        String requestName = request.getName();
        String requestDesc = request.getDescription();

        if(!Objects.equals(currentName, requestName)) {
            if (repository.existsByName(requestName)) {
                throw new CategoryAlreadyExistsException("Category name exists already");
            }
            category.setName(request.getName());
        }

        if(!Objects.equals(currentDesc, requestDesc)) {
            category.setDescription(requestDesc);
        }

        return mapper.toResponse(category);
    }

    @Transactional
    public void deleteCategory(Long id) {
        Category category = repository.findByIdAndEnabled(id, true)
                .orElseThrow(() -> new CategoryNotFoundException("Category with id: "+ id +" was not found"));
        category.setEnabled(false);
    }
}
