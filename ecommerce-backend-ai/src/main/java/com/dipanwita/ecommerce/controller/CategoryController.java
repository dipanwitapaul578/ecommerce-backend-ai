package com.dipanwita.ecommerce.controller;

import com.dipanwita.ecommerce.dto.CategoryDto;
import com.dipanwita.ecommerce.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {


    private final CategoryService categoryService;

    @PostMapping
    public CategoryDto createCategory(
            @Valid @RequestBody CategoryDto categoryDto) {

        return categoryService.createCategory(categoryDto);
    }

    @GetMapping
    public List<CategoryDto> getAllCategories() {

        return categoryService.getAllCategories();
    }
    @GetMapping("/{id}")
    public CategoryDto getCategoryById(@PathVariable Long id) {

        return categoryService.getCategoryById(id);
    }
    @PutMapping("/{id}")
    public CategoryDto updateCategory(
            @PathVariable Long id,
             @Valid @RequestBody CategoryDto categoryDto) {

        return categoryService.updateCategory(id, categoryDto);
    }
    @DeleteMapping("/{id}")
    public String deleteCategory(@PathVariable Long id) {

        categoryService.deleteCategory(id);

        return "Category deleted successfully.";
    }
}

