package org.example.democodeslide.Service;

import lombok.RequiredArgsConstructor;
import org.example.democodeslide.dto.ProductRequest;
import org.example.democodeslide.dto.ProductResponse;
import org.example.democodeslide.entity.Category;
import org.example.democodeslide.entity.Product;
import org.example.democodeslide.mapper.CategoryMapper;
import org.example.democodeslide.repository.CategoryRepository;
import org.example.democodeslide.repository.ProductRepository;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public ProductResponse createProduct(ProductRequest request) {
        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));

        Product product = new Product();
        product.setName(request.name());
        product.setPrice(request.price());
        product.setCategory(category);

        Product saved = productRepository.save(product);

        return new ProductResponse(saved.getId(), saved.getName(), saved.getPrice());
    }

    @Override
    public Page<ProductResponse> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable)
                .map(p -> new ProductResponse(p.getId(), p.getName(), p.getPrice()));
    }
}

