package org.example.storemanagement.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record UpdateProductRequest(
        @NotBlank
        String name,
        String description,
        @Positive
        @NotNull
        BigDecimal price
) {
}
