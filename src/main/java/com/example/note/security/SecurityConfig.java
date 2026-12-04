
package com.example.note.security;

import com.example.note.entity.AppRole;
import com.example.note.entity.Role;
import com.example.note.repo.RoleRepo;
import com.example.note.repo.UserRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;

import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain defaultSecurityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .csrf(AbstractHttpConfigurer::disable)

                .authorizeHttpRequests(requests ->
                        requests
                                .requestMatchers("/error").permitAll()
                                .anyRequest().authenticated()
                )


                .httpBasic(Customizer.withDefaults());

        return http.build();
    }


    @Bean
    public CommandLineRunner initData(RoleRepo roleRepo, UserRepo userRepo){
        return args -> {
            Role userRole= roleRepo.findByRoleName(AppRole.ROLE_USER).
                    orElseGet(()-> roleRepo.save(new Role(AppRole.ROLE_USER)));

            Role adminRole = roleRepo.findByRoleName(AppRole.ROLE_ADMIN).
                    orElseGet(() -> roleRepo.save(new Role(AppRole.ROLE_ADMIN)));
        };
    }

}
