package com.example.payload;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SaleRequest {
    @NotEmpty
    private List<LineItem> items;
    private BigDecimal discount;

    @Data
    @AllArgsConstructor
    public static class LineItem {
        @NotNull
        private Long productId;

        @Min(1)
        private int quantity;

    }
}
