package com.example.Task_Management.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Disable CSRF because we are developing locally
            .csrf(csrf -> csrf.disable())
            // Authorize our task endpoints to be accessed by anyone for now
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/tasks/**").permitAll()
                .anyRequest().authenticated()
            );
            
        return http.build();
    }
}