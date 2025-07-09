package com.example.service.impl;

import com.example.model.Product;
import com.example.payload.SaleRequest;
import com.example.payload.SaleResponse;
import com.example.repository.ProductRepository;
import com.example.service.SaleService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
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

        // Distribute discount proportionally
        BigDecimal discount = request.getDiscount() != null ? request.getDiscount() : BigDecimal.ZERO;
        BigDecimal totalAfterDiscount = BigDecimal.ZERO;
        for (SaleResponse.LineItemTotal item : itemTotals) {

            /* proportion - lineTotal/grandTotal & itemDiscount = proportion * discount
            Example: Product A, quantity 2, unit price= 20.
            lineTotal would 2 * 20 = 40
            Product B, quantity 1, unit price=60
            linetotal = 1 * 60 = 60
            grandTotal =100.
            flat discount = 10
            Per formula above, Product A ==> proportion=0.40, itemDiscount=0.40 * 10 = 4.
            Product B => proportion=60/100 = 0.60, itemDiscount=0.60*10 = 6
             */

            BigDecimal proportion = item.getLineTotal().divide(grandTotal, 10, RoundingMode.HALF_UP);
            BigDecimal itemDiscount = proportion.multiply(discount).setScale(2, RoundingMode.HALF_UP);
            //System.out.println("Proportional discount: "+item + " GrandTotal: "+ grandTotal + " Propor: " + proportion + " ItemDiscount: " + itemDiscount);
            item.setDiscount(itemDiscount);
            BigDecimal afterDiscount = item.getLineTotal().subtract(itemDiscount).setScale(2);
            item.setLineTotalAfterDiscount(afterDiscount);
            totalAfterDiscount = totalAfterDiscount.add(afterDiscount);
        }

        SaleResponse response = new SaleResponse();
        response.setItems(itemTotals);
        response.setGrandTotal(grandTotal);
        response.setDiscount(discount);
        response.setGrandTotalAfterDiscount(totalAfterDiscount);
        return response;
    }
}
