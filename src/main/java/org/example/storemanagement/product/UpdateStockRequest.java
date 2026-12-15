package org.example.storemanagement.product;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record UpdateStockRequest (
        @PositiveOrZero
        @NotNull
        Integer stockQuantity
) {
}
