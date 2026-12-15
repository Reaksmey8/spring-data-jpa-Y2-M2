package co.istad.springmvcy2.config;

import co.istad.springmvcy2.model.Role;
import co.istad.springmvcy2.repository.role.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class RoleDataInitializer {

    private final RoleRepository roleRepository;

    // បង្កើត Role ដំបូងៗ ("USER", "ADMIN", "CUSTOMER") ចូល Table roles ដោយស្វ័យប្រវត្តិពេល App ចាប់ផ្តើម
    @Bean
    public CommandLineRunner initRoles() {
        return args -> {
            List<String> defaultRoles = List.of("USER", "ADMIN", "CUSTOMER");
            for (String roleName : defaultRoles) {
                if (roleRepository.findByName(roleName).isEmpty()) {
                    Role role = new Role();
                    role.setName(roleName);
                    roleRepository.save(role);
                }
            }
        };
    }
}
