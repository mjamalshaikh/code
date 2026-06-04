package com.riseupyourself.platform.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
            // 1. Disable CSRF protection (commonly done for stateless REST APIs)
            .csrf(csrf -> csrf.disable()) 
            
            // 2. Configure endpoint authorization rules
            .authorizeHttpRequests(auth -> auth
                //.requestMatchers("/public/**").permitAll()   // Public endpoints open to everyone
                .requestMatchers("/admin/**").hasRole("ADMIN") // Admin endpoints restricted by role
                .anyRequest().authenticated()                // All other requests require authentication
            )
            
            // 3. Configure the application as an OAuth2 Resource Server accepting JWTs
            .oauth2ResourceServer(oauth2 -> oauth2
                .jwt(Customizer.withDefaults())
            );

        return httpSecurity.build();
    }
}
