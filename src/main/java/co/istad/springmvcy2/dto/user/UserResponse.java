package co.istad.springmvcy2.dto.user;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String name,
        String username,
        String email,
//        String password,
        Boolean isActive
) {
}
