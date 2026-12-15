package co.istad.springmvcy2.security;

import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // កំណត់ FilterChain សម្រាប់ការពារ API Endpoints ទាំងអស់
    @Bean
    public SecurityFilterChain apiSecurity(HttpSecurity http) throws Exception {

        // 1. Security Mechanism -> ប្រើ HTTP Basic Authentication (username & password ក្នុង Header)
        http.httpBasic(Customizer.withDefaults());

        // 2. Session Stateless -> មិនរក្សា Session លើ Server (សមស្របសម្រាប់ REST API)
        http.sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        // 3. Endpoint Security -> កំណត់សិទ្ធិចូលប្រើតាម URL និង HTTP Method
        http.authorizeHttpRequests(endpoint -> endpoint
                // អនុញ្ញាតឱ្យ DispatcherType.ERROR / /error បង្ហាញ Error ពិតប្រាកដ (400/404/500) កុំឱ្យប្តូរទៅជា 401
                .dispatcherTypeMatchers(DispatcherType.ERROR, DispatcherType.ASYNC).permitAll()
                .requestMatchers("/error").permitAll()
                // អនុញ្ញាតឱ្យបើក API Docs (/docs), Swagger UI, និងឯកសារ Media (/media/**) ដោយមិនបាច់ Login
                .requestMatchers("/docs", "/docs/**", "/scalar/**", "/v3/api-docs/**", "/swagger-ui/**", "/media/**").permitAll()
                // អនុញ្ញាតឱ្យ Register User ថ្មី (POST /api/v1/users) ដោយមិនបាច់ Login
                .requestMatchers(HttpMethod.POST, "/api/v1/users").permitAll()
                // អនុញ្ញាតឱ្យមើល Products & Categories ដោយសេរី
                .requestMatchers(HttpMethod.GET,
                        "/api/v1/products", "/api/v1/products/**",
                        "/api/v1/category", "/api/v1/category/**").permitAll()
                // ទាមទារ Role ADMIN សម្រាប់បន្ថែម កែប្រែ ឬលុប Product & Category
                .requestMatchers("/api/v1/products", "/api/v1/products/**",
                        "/api/v1/category", "/api/v1/category/**").hasRole("ADMIN")
                // Endpoints ផ្សេងទៀតទាំងអស់ត្រូវការ Authentication (Login)
                .anyRequest().authenticated()
        );

        // 4. Disable CSRF token -> បិទ CSRF ព្រោះជា Stateless REST API
        http.csrf(AbstractHttpConfigurer::disable);

        return http.build();
    }

    // ភ្ជាប់ Database User (UserDetailsService) ជាមួយ PasswordEncoder (BCrypt)
    // ដាក់ @Bean ក្នុង @Configuration class ដើម្បីចៀសវាងបញ្ហា Circular Dependency
    @Bean
    public DaoAuthenticationProvider daoAuthProvider(
            PasswordEncoder passwordEncoder,
            UserDetailsService userDetailsService
    ) {
        // Spring Security 7 / Boot 4 តម្រូវឱ្យបញ្ជូន userDetailsService តាម Constructor
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }
}
