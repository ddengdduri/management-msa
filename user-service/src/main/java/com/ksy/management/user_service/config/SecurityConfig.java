package com.ksy.management.user_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/h2-console/**",
                    "/api/employee/**"
                ).permitAll()
                .anyRequest().permitAll() // 또는 authenticated()로 바꿔도 됨
            )
            .headers(headers -> headers.frameOptions().disable())
            .httpBasic(Customizer.withDefaults()); // Postman에서 Basic Auth 요청 받을 수 있게 설정

        return http.build();
    }
}

