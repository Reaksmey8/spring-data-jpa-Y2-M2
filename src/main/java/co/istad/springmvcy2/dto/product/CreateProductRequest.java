package co.istad.springmvcy2.dto.product;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateProductRequest(

        @NotBlank(message = "Name is required")
        @Size(min = 2, max = 150)
        String name,

        @Positive(message = "Price must be greater than 0")
        BigDecimal price,

        @NotNull
        String description,

        @NotNull
        @PositiveOrZero
        Integer quantity,

        Boolean isAvailable
) {
}
