package co.istad.springmvcy2.dto.product;

import co.istad.springmvcy2.dto.category.CategoryResponse;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record ProductResponse(
    UUID id,
    String name,
    String description,
    BigDecimal price,
    Integer quantity,
    Boolean isAvailable,
    LocalDateTime createdAt,
    CategoryResponse category

) {
}
