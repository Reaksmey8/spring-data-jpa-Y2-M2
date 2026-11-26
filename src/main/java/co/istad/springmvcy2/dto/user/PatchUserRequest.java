package co.istad.springmvcy2.dto.user;

public record PatchUserRequest(
        String name,
        String username,
        String email,
        Boolean isActive
) {
}
