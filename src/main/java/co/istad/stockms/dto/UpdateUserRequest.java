package co.istad.stockms.dto;

public record UpdateUserRequest(
        String name,
        Boolean isActive
) {
}
