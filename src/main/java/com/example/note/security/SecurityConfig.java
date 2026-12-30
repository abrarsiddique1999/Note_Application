package com.example.note.security;

import com.example.note.entity.AppRole;
import com.example.note.entity.Role;
import com.example.note.entity.User;
import com.example.note.repo.RoleRepo;
import com.example.note.repo.UserRepo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import java.time.LocalDate;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Security Filter Chain
    @Bean
    public SecurityFilterChain defaultSecurityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(requests ->
                        requests
                                .requestMatchers("/api/admin/**")
                                .hasRole("ADMIN")
                                .anyRequest()
                                .authenticated()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    // Password Encoder
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Initialize Roles and Users
    @Bean
    public CommandLineRunner initData(
            RoleRepo roleRepo,
            UserRepo userRepo,
            PasswordEncoder passwordEncoder) {

        return args -> {

            // Create USER Role
            Role userRole = roleRepo
                    .findByRoleName(AppRole.ROLE_USER)
                    .orElseGet(() ->
                            roleRepo.save(
                                    new Role(AppRole.ROLE_USER)
                            )
                    );

            // Create ADMIN Role
            Role adminRole = roleRepo
                    .findByRoleName(AppRole.ROLE_ADMIN)
                    .orElseGet(() ->
                            roleRepo.save(
                                    new Role(AppRole.ROLE_ADMIN)
                            )
                    );

            // Create Normal User
            if (!userRepo.existsByUserName("user1")) {

                User user1 = new User(
                        "user1",
                        "user1@gmail.com",
                        passwordEncoder.encode("password")
                );

                user1.setAccountNonLocked(true);
                user1.setAccountNonExpired(true);
                user1.setCredentialsNonExpired(true);
                user1.setEnabled(true);

                user1.setCredentialsExpiryDate(
                        LocalDate.now().plusYears(1)
                );

                user1.setAccountExpiryDate(
                        LocalDate.now().plusYears(1)
                );

                user1.setTwoFactorEnabled(false);
                user1.setSignUpMethod("email");
                user1.setRole(userRole);

                userRepo.save(user1);
            }

            // Create Admin User
            if (!userRepo.existsByUserName("admin")) {

                User admin = new User(
                        "admin",
                        "admin@gmail.com",
                        passwordEncoder.encode("password")
                );

                admin.setAccountNonLocked(true);
                admin.setAccountNonExpired(true);
                admin.setCredentialsNonExpired(true);
                admin.setEnabled(true);

                admin.setCredentialsExpiryDate(
                        LocalDate.now().plusYears(1)
                );

                admin.setAccountExpiryDate(
                        LocalDate.now().plusYears(1)
                );

                admin.setTwoFactorEnabled(false);
                admin.setSignUpMethod("email");
                admin.setRole(adminRole);

                userRepo.save(admin);
            }
        };
    }
}