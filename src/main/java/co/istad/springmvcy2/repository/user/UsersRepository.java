package co.istad.springmvcy2.repository.user;

import co.istad.springmvcy2.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UsersRepository extends JpaRepository<User, UUID> {

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    List<User> id(UUID id);

    Optional<User> findByUsername(String name);

}
