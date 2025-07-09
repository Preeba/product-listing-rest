package com.example.service.impl;

import com.example.model.Product;
import com.example.payload.SaleRequest;
import com.example.payload.SaleResponse;
import com.example.repository.ProductRepository;
import com.example.service.SaleService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

class SaleServiceImplTest {

    private ProductRepository productRepository;

    private SaleService saleService;

    @BeforeEach
    void setUp() {
        productRepository = mock(ProductRepository.class);
        saleService = new SaleServiceImpl(productRepository);
    }

    @Test
    void testCreateSaleSuccessfullyCreatesSaleResponse() {
        // Given
        SaleRequest.LineItem item1 = new SaleRequest.LineItem(1L, 2); // 2*10 = 20
        SaleRequest.LineItem item2 = new SaleRequest.LineItem(2L, 1); // 1 * 15 = 15
        SaleRequest request = new SaleRequest(List.of(item1, item2), BigDecimal.ZERO);

        Product product1 = new Product(1L, "Product1", new BigDecimal(10.00), Instant.now());
        Product product2 = new Product(2L, "Product2", new BigDecimal(15.00), Instant.now());

        Mockito.when(productRepository.findById(1L)).thenReturn(Optional.of(product1));
        Mockito.when(productRepository.findById(2L)).thenReturn(Optional.of(product2));

        SaleResponse response = saleService.createSale(request);

        // assertion
        assertEquals(new BigDecimal(35.00), response.getGrandTotal());
        assertEquals(2, response.getItems().size());
        SaleResponse.LineItemTotal itemTotal1 = response.getItems().get(0);
        //System.out.println(itemTotal1);
        assertEquals(1L, itemTotal1.getProductId());
        assertEquals(2, itemTotal1.getQuantity());
        assertEquals(new BigDecimal(10.00), itemTotal1.getUnitPrice());
        assertEquals(new BigDecimal(20.00), itemTotal1.getLineTotal());

        SaleResponse.LineItemTotal itemTotal2 = response.getItems().get(1);
        assertEquals(2L, itemTotal2.getProductId());
        assertEquals(1, itemTotal2.getQuantity());
        assertEquals(new BigDecimal(15.00), itemTotal2.getUnitPrice());
        assertEquals(new BigDecimal(15.00), itemTotal2.getLineTotal());
    }

    @Test
    void testCreateSaleThrowsExceptionIfInvalidQuanityt() {
        // Given
        SaleRequest.LineItem item = new SaleRequest.LineItem(1L, 0); // 0 quantity, illegalArgumentExc
        SaleRequest request = new SaleRequest(List.of(item), BigDecimal.ZERO);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            saleService.createSale(request);
        });

        assertEquals("Item quantity can't be less than 0.", exception.getMessage());
    }

    @Test
    void testCreateSaleThrowsExceptionIfProductNotFound() {
        // Given
        SaleRequest.LineItem item = new SaleRequest.LineItem(100L, 1);
        SaleRequest request = new SaleRequest(List.of(item), BigDecimal.ZERO);
        Mockito.when(productRepository.findById(100L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(EntityNotFoundException.class, () -> {
            saleService.createSale(request);
        });

        assertEquals("Product with ID: 100 not found", exception.getMessage());
    }


}