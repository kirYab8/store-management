package org.example.storemanagement.product;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record ProductSearchFilter(
        String name,
        @PositiveOrZero
        BigDecimal minPrice,
        @PositiveOrZero
        BigDecimal maxPrice,
        Boolean active,
        @PositiveOrZero
        Integer page,
        @Max(100)
        @Positive
        Integer size
) {
}
