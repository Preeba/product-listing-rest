package com.example.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaleResponse {
    private List<LineItemTotal> items;
    private BigDecimal grandTotal; // grand total

    @Data
    public static class LineItemTotal {
        private Long productId;
        private int quantity;
        private BigDecimal unitPrice;
        private BigDecimal lineTotal; // unit price * quantity
    }
}
