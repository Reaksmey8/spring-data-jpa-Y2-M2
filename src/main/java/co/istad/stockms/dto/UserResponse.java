package co.istad.stockms.dto;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String name,
        Boolean isActive
) {
}
