package org.example.democodeslide.mapper;

import org.example.democodeslide.dto.CategoryRequest;
import org.example.democodeslide.dto.CategoryResponse;
import org.example.democodeslide.dto.ProductResponse;
import org.example.democodeslide.entity.Category;
import org.example.democodeslide.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    Category toEntity(CategoryRequest request);
    CategoryResponse toResponse(Category category);

    // MapStruct will use this for mapping Product -> ProductResponse when mapping the list
    ProductResponse toProductResponse(Product product);
}