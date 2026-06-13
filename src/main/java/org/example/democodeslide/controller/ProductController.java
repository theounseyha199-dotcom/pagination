package org.example.democodeslide.controller;

import lombok.RequiredArgsConstructor;
import org.example.democodeslide.Service.ProductService;
import org.example.democodeslide.dto.ProductRequest;
import org.example.democodeslide.dto.ProductResponse;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public ProductResponse createProduct(@RequestBody ProductRequest request) {
        return productService.createProduct(request);
    }

    @GetMapping
    public Page<ProductResponse> getAllProducts(Pageable pageable) {
        return productService.getAllProducts(pageable);
    }
}

