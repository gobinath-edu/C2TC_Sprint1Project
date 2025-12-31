package com.mallfusion.customerservicefusionproject.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class CustomerFusionSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            // Disable CSRF completely
            .csrf(csrf -> csrf.disable())

            // Disable default login form & basic auth
            .formLogin(form -> form.disable())
            .httpBasic(basic -> basic.disable())

            // Allow all requests
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/**").permitAll()
                .anyRequest().permitAll()
            );

        return http.build();
    }
}
