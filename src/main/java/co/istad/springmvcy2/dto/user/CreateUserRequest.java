package co.istad.springmvcy2.dto.user;

public record CreateUserRequest(

        String name,

        String username,

        String email,

        String password

) {
}
