package com.example.service;

import com.example.payload.ProductRequest;
import com.example.payload.ProductResponse;
import org.springframework.stereotype.Service;

@Service
public interface ProductService {
    ProductResponse createProduct(ProductRequest productRequest);
}
