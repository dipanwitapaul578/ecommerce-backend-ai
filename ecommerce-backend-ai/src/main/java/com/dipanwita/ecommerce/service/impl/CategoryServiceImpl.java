package com.dipanwita.ecommerce.service.impl;

import com.dipanwita.ecommerce.dto.CategoryDto;
import com.dipanwita.ecommerce.entity.Category;
import com.dipanwita.ecommerce.exception.ResourceNotFoundException;
import com.dipanwita.ecommerce.repository.CategoryRepository;
import com.dipanwita.ecommerce.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {

        Category category = Category.builder()
                .name(categoryDto.getName())
                .build();

        Category savedCategory = categoryRepository.save(category);

        return CategoryDto.builder()
                .id(savedCategory.getId())
                .name(savedCategory.getName())
                .build();
    }
    @Override
    public List<CategoryDto> getAllCategories() {

        return categoryRepository.findAll()
                .stream()
                .map(category -> CategoryDto.builder()
                        .id(category.getId())
                        .name(category.getName())
                        .build())
                .toList();
    }
    @Override
    public CategoryDto getCategoryById(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found with id " + id));

        return CategoryDto.builder()
                .id(category.getId())
                .name(category.getName())
                .build();
    }
    @Override
    public CategoryDto updateCategory(Long id, CategoryDto categoryDto) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found with id " + id));

        category.setName(categoryDto.getName());

        Category updatedCategory = categoryRepository.save(category);

        return CategoryDto.builder()
                .id(updatedCategory.getId())
                .name(updatedCategory.getName())
                .build();
    }
    @Override
    public void deleteCategory(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found with id " + id));

        categoryRepository.delete(category);
    }
}
