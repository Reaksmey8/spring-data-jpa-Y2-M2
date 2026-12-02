package co.istad.springmvcy2.dto.product;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponse(

    String name,
    String description,
    BigDecimal price,
    Integer quantity,
    Boolean isAvailable,
    LocalDateTime createdAt

) {
}
