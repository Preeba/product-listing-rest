package com.example.service.impl;

import com.example.model.Product;
import com.example.payload.ProductRequest;
import com.example.payload.ProductResponse;
import com.example.repository.ProductRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;


class ProductServiceImplTest {

    private ProductRepository repository;
    private ProductServiceImpl service;

    @BeforeEach
    void setUp(){
        repository = mock(ProductRepository.class);
        service = new ProductServiceImpl(repository);
    }

    @AfterEach
    void tearDown() {
        reset(repository);
    }

    @Test
    void createProductShouldSaveAndReturnResponse() {
        ProductRequest request = ProductRequest.builder()
                .name("Test Product 1")
                .price(new BigDecimal(12.34))
                .build();

        Product savedProduct = Product.builder()
                .id(1L)
                .name("Test Product 1")
                .price(new BigDecimal("12.34"))
                .createdAt(Instant.now())
                .build();

        when(repository.save(any(Product.class))).thenReturn(savedProduct);
        ProductResponse response = service.createProduct(request);

        // assertions
        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getName()).isEqualTo("Test Product 1");
        assertThat(response.getPrice()).isEqualByComparingTo("12.34");
        assertThat(response.getCreatedAt()).isNotNull();
    }

    @Test
    void getAllProductsShouldReturnListOfProductResponses() {
        Product p1 = Product.builder()
                .id(1L)
                .name("P1")
                .price(new BigDecimal("10.00"))
                .createdAt(Instant.now())
                .build();
        Product p2 = Product.builder()
                .id(2L)
                .name("P2")
                .price(new BigDecimal("20.00"))
                .createdAt(Instant.now())
                .build();

        when(repository.findAll()).thenReturn(Arrays.asList(p1, p2));
        List<ProductResponse> responses = service.getAllProducts();

        // Assert
        assertThat(responses).hasSize(2);
        assertThat(responses.get(0).getName()).isEqualTo("P1");
        assertThat(responses.get(1).getName()).isEqualTo("P2");
    }

    @Test
    void createProductShouldThrowExceptionIfProductRequestIsNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.createProduct(null);
        });
    }

    @Test
    void createProductShouldThrowExceptionIfPriceIsNull() {
        ProductRequest request = ProductRequest.builder()
                .name("test product")
                .build();
        assertThrows(IllegalArgumentException.class, () -> {
           service.createProduct(request);
        });
    }

    @Test
    void createProductShouldThrowExceptionIfNameIsNull() {
        ProductRequest request = ProductRequest.builder()
                .name(null)
                .price(new BigDecimal(10))
                .build();
        assertThrows(IllegalArgumentException.class, () -> {
            service.createProduct(request);
        });
    }

    @Test
    void createProductShouldThrowExceptionIfNameIsMissing() {
        ProductRequest request = ProductRequest.builder()
                .price(new BigDecimal(10))
                .build();
        assertThrows(IllegalArgumentException.class, () -> {
            service.createProduct(request);
        });
    }
}