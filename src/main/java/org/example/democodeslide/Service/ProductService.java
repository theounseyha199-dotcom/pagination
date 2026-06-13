package org.example.democodeslide.Service;

import org.example.democodeslide.dto.ProductRequest;
import org.example.democodeslide.dto.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductService {
    ProductResponse createProduct(ProductRequest request);
    Page<ProductResponse> getAllProducts(Pageable pageable);
}

