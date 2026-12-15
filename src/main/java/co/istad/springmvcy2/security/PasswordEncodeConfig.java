package co.istad.springmvcy2.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordEncodeConfig {

    // បង្កើត Bean BCryptPasswordEncoder សម្រាប់ Hash Password ពេល Register និងផ្ទៀងផ្ទាត់ពេល Login
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
