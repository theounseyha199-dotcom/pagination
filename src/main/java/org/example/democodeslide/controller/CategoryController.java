package org.example.democodeslide.controller;


import lombok.RequiredArgsConstructor;
import org.example.democodeslide.Service.CategoryService;
import org.example.democodeslide.dto.CategoryRequest;
import org.example.democodeslide.dto.CategoryResponse;
import org.example.democodeslide.entity.Category;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping
    public Page<CategoryResponse> getAllCategory(Pageable pageable) {
        return categoryService.getAllCategory(pageable);
    }
    @PostMapping
    public CategoryResponse createCategory(
            @RequestBody CategoryRequest request) {

        return categoryService.createCategory(request);
    }

}
