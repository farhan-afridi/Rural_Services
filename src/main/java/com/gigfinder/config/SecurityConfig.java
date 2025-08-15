package com.gigfinder.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity(jsr250Enabled = true)  // Enables @RolesAllowed annotations
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
          .csrf(csrf -> csrf.disable())  // Disable CSRF for APIs; consider enabling later
          .authorizeHttpRequests(auth -> auth
              // Allow unauthenticated access to authentication endpoints and categories
              .requestMatchers("/api/auth/**", "/api/categories/**", "/error", "/actuator/**").permitAll()
              
              // Temporarily allow public access to workers API for testing (remove permitAll and enable below for production)
              .requestMatchers("/api/workers/**").permitAll()  // <-- Changed here for temporary testing
              // .requestMatchers("/api/workers/**").hasRole("WORKER")  // <-- Use this in production
      
              // Protect jobs API: only authenticated CLIENT or WORKER roles
              .requestMatchers("/api/jobs/**").hasAnyRole("CLIENT", "WORKER")
              
              // All other requests require authentication
              .anyRequest().authenticated()
          )
          .httpBasic(Customizer.withDefaults());  // Basic auth for quick testing; replace with JWT filter later

        return http.build();
    }
}
