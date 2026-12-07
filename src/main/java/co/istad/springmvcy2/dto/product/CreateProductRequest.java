package co.istad.springmvcy2.dto.product;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateProductRequest(

        @NotBlank(message = "Name is required")
        @Size(min = 2, max = 150, message = "Name must be between 2 and 150")
        String name,

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be greater than 0")
        BigDecimal price,

        @NotNull
        String description,

        @NotNull
        @PositiveOrZero(message = "Quantity must be greater than 0")
        Integer quantity,

        Boolean isAvailable,

        @NotNull(message = "category is required")
        Integer categoryId
) {
}
