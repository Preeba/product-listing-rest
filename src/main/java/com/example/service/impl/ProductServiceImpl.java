package com.example.service.impl;

import com.example.model.Product;
import com.example.payload.ProductRequest;
import com.example.payload.ProductResponse;
import com.example.repository.ProductRepository;
import com.example.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProductResponse createProduct(ProductRequest productRequest) {
        if (productRequest == null) {
            throw new IllegalArgumentException("ProductRequest must not be null");
        }
        if (productRequest.getName() == null || productRequest.getName().isBlank()) {
            throw new IllegalArgumentException("Product name must not be null");
        }
        if (productRequest.getPrice() == null) {
            throw new IllegalArgumentException("Product price must not be null");
        }

        Product newProduct = Product.builder()
                .name(productRequest.getName())
                .price(productRequest.getPrice())
                .build();

        // Save via JPA(ID generated automatically)
        Product saved = repository.save(newProduct);

        return ProductResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .price(saved.getPrice())
                .createdAt(saved.getCreatedAt())
                .build();
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        List<Product> products = repository.findAll();
        return products.stream().map(product -> ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .createdAt(product.getCreatedAt())
                .build()
        ).toList();
    }
}
