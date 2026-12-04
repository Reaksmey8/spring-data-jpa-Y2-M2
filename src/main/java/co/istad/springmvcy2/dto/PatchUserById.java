package co.istad.springmvcy2.dto;

import java.util.UUID;

public record PatchUserById(
        String name,
        String password,
        Boolean isActive

) {
}
