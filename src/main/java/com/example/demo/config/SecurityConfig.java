package com.example.demo.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.example.demo.repository.UserRepository;
import com.example.demo.model.User;

/**
 * Security configuration for the application.
 * Defines HTTP security rules, password encoding, and optional admin initialization.
 * 
 * @author Matej Mecar
 */
@Configuration
public class SecurityConfig {

    /**
     * Configures the Spring Security filter chain.
     *
     * @param http the {@link HttpSecurity} instance used to configure HTTP security
     * @return a fully configured {@link SecurityFilterChain}
     * @throws Exception if the security configuration fails
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
            .cors(cors -> {})
            .headers(headers -> headers.frameOptions(frame -> frame.disable()))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/", 
                    "/index.html",
                    "/home.html",
                    "/css/**",
                    "/js/**",
                    "/images/**",
                    "/favicon.ico",
                    "/api/auth/**",
                    "/h2-console/**"
                ).permitAll()
                .anyRequest().permitAll()
            );

        return http.build();
    }
    
    /**
     * Provides a BCrypt-based password encoder.
     *
     * @return an instance of {@link BCryptPasswordEncoder}
     */
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

     /**
     * Initializes the default admin account if it does not already exist.
     *
     * @param repo    the user repository
     * @param encoder the password encoder
     * @return a {@link CommandLineRunner} that performs admin initialization
     */
    @Bean
    public CommandLineRunner initAdmin(UserRepository repo, BCryptPasswordEncoder encoder) {
        return args -> {
            if (repo.findByEmail("admin@spolujazdy.sk").isEmpty()) {
                User admin = User.builder()
                    .email("admin@spolujazdy.sk")
                    .name("Administrator")
                    .phone("+421900000000")
                    .password(encoder.encode("admin123"))
                    .role(User.Role.ADMIN)
                    .build();

                repo.save(admin);
            }
        };
    }
}


