package co.istad.stockms.dto;

import java.util.UUID;

public record PatchUserById(
        String name,
        String password,
        Boolean isActive

) {
}
