package co.istad.springmvcy2.dto;

public record UpdateUserRequest(
        String name,
        Boolean isActive
) {
}
