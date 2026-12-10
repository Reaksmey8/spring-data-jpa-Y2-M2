package co.istad.springmvcy2.repository;

import co.istad.springmvcy2.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    // native SQL VS JPQL
    @Query(
            value = """
            SELECT EXISTS (
            SELECT u FROM User as u
            WHERE u.username = ?1 )
            """, nativeQuery = false)
    boolean existsByUsername(String name);
//    boolean findByUsernameIgnoreCase(String username);
//    SELECT EXISTS(
//            SELECT * FROM
//            users WHERE id = '785fdf73-fca5-463a-921b-da2b7ca0bc2b'
//    );


//    Optional<User> findByUsername(String username);

    Optional<User> findByUsernameAndIsActive(String username, Boolean isActive);

}
