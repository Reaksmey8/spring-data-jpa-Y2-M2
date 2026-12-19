package co.istad.stockms.repository;

import co.istad.stockms.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    @Query(
            value = """
    SELECT EXISTS (
        SELECT u FROM User as u
        WHERE u.username = ?1
    )
""", nativeQuery = false
    )
    boolean findByUsernameIgnoreCase(String username);

//    Optional<User> findByUsername(String username);

    Optional<User> findByUsernameAndIsActive(String username, Boolean isActive);

}
