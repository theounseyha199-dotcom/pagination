package org.example.democodeslide.Service;

import org.example.democodeslide.dto.CategoryRequest;
import org.example.democodeslide.dto.CategoryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryService {
    Page<CategoryResponse> getAllCategory(Pageable pageable);
    CategoryResponse createCategory(CategoryRequest categoryRequest);
    CategoryResponse getCategoryById(Integer id);
    void delete(Integer id);
}
