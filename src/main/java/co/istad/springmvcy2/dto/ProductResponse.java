package co.istad.springmvcy2.dto;

import java.math.BigDecimal;

public record ProductResponse(
        String id,
        String name,
        String description,
        BigDecimal price,
        Integer qty,
        Boolean isAvailable
) {
}
