package co.istad.springmvcy2.repository.role;

import co.istad.springmvcy2.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Integer> {

    // ស្វែងរក Role តាមឈ្មោះ (ឧ. "USER", "ADMIN") ពេលបង្កើត User ថ្មី
    Optional<Role> findByName(String name);
}
