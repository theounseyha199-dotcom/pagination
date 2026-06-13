package org.example.democodeslide.Service;

import lombok.RequiredArgsConstructor;
import org.example.democodeslide.dto.CategoryRequest;
import org.example.democodeslide.dto.CategoryResponse;
import org.example.democodeslide.entity.Category;
import org.example.democodeslide.mapper.CategoryMapper;
import org.example.democodeslide.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService{

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    @Override
    public Page<CategoryResponse> getAllCategory(Pageable pageable) {
        return categoryRepository.findAll(pageable)
                .map(categoryMapper::toResponse);
    }

    @Override
    public CategoryResponse createCategory(CategoryRequest categoryRequest) {
        Category category = categoryMapper.toEntity(categoryRequest);
        Category saveCategory = categoryRepository.save(category);
        return categoryMapper.toResponse(saveCategory);
    }

    @Override
    public CategoryResponse getCategoryById(Integer id) {
        return null;
    }

    @Override
    public void delete(Integer id) {

    }
}
