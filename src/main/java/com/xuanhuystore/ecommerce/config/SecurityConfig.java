package com.xuanhuystore.ecommerce.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        // Cấu hình tạm thời: Cho phép truy cập MỌI request mà KHÔNG cần xác thực
        http.authorizeHttpRequests(authorize -> authorize.anyRequest().permitAll())
                // Vô hiệu hóa CSRF cho môi trường Dev đơn giản (Nên bật trong môi trường Production)
                .csrf().disable();

        return http.build();
    }
}