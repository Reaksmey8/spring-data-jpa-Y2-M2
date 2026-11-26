package co.istad.springmvcy2.dto.user;

public record UpdateUserRequest(
        String name,
        String username,
        String email,
        Boolean isActive
) {
}
