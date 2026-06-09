package com.learning.config;

import com.learning.security.JwtAuthenticationEntryPoint;
import com.learning.security.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Trung tâm đầu não cấu hình Bảo mật toàn hệ thống.
 */
@Configuration
@EnableWebSecurity // Bật tính năng bảo mật Web
@EnableMethodSecurity // Bật tính năng chặn quyền ở từng method (dùng @PreAuthorize("hasRole('ADMIN')"))
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationEntryPoint unauthorizedHandler;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    // Cung cấp công cụ mã hóa mật khẩu (BCrypt) cho Spring dùng
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Công cụ làm nhiệm vụ so sánh mật khẩu lúc User đăng nhập
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    // Cấu hình các luật lệ giao thông (Luật chặn API)
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable) // Tắt CSRF vì ứng dụng REST API dùng JWT không bị lỗi này
                .exceptionHandling(exception -> exception.authenticationEntryPoint(unauthorizedHandler)) // Lỗi 401 nhảy vào đây
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // Tắt Session (Cookie) vì ta dùng Token
                .authorizeHttpRequests(auth -> auth
                        // Các API được thả rông (permitAll), ai cũng gọi được
                        .requestMatchers("/api/v1/auth/**").permitAll() 
                        .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll() // Thả rông Swagger
                        .requestMatchers("/error").permitAll() // Thả rông đường dẫn lỗi nội bộ
                        // Toàn bộ các API khác BẮT BUỘC phải mang theo Token
                        .anyRequest().authenticated() 
                );

        // Đặt tấm lá chắn JwtAuthenticationFilter đứng ngay trước cánh cửa chính của Spring Security
        // Để nó kiểm tra Token trước khi đưa vào hệ thống
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
