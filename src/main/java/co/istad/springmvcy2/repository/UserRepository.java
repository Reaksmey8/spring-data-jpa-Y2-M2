package co.istad.springmvcy2.repository;

import co.istad.springmvcy2.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

     Optional<User> findByUsernameIgnoreCase(String username);

//    Optional<User> findByUsername(String username);

    Optional<User> findByUsernameAndIsActive(String username, Boolean isActive);

}
