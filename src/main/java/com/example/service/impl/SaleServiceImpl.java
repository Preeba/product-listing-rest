package com.example.service.impl;

import com.example.model.Product;
import com.example.payload.SaleRequest;
import com.example.payload.SaleResponse;
import com.example.repository.ProductRepository;
import com.example.service.SaleService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class SaleServiceImpl implements SaleService {

    private final ProductRepository productRepository;

    public SaleServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public SaleResponse createSale(SaleRequest request) {
        BigDecimal grandTotal = BigDecimal.ZERO;

        List<SaleResponse.LineItemTotal> itemTotals = new ArrayList<>();

        for (SaleRequest.LineItem item : request.getItems()) {
            if (item.getQuantity() <= 0) {
                throw new IllegalArgumentException("Item quantity can't be less than 0.");
            }
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new EntityNotFoundException("Product with ID: " + item.getProductId() + " not found"));

            // calculate line item total
            BigDecimal unitPrice = product.getPrice();
            BigDecimal lineTotal = unitPrice.multiply(BigDecimal.valueOf(item.getQuantity()));

            // accumulate grandTotal value
            grandTotal = grandTotal.add(lineTotal);

            // Map to SaleResponse Model
            SaleResponse.LineItemTotal lineItemTotal = new SaleResponse.LineItemTotal();
            lineItemTotal.setLineTotal(lineTotal);
            lineItemTotal.setQuantity(item.getQuantity());
            lineItemTotal.setProductId(item.getProductId());
            lineItemTotal.setUnitPrice(unitPrice);
            itemTotals.add(lineItemTotal);
        }

        SaleResponse response = new SaleResponse(itemTotals, grandTotal);
        return response;
    }
}
